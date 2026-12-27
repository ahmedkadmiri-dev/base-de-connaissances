
def call(Map config) {

    pipeline {

        agent any

        tools {
            jdk 'jdk21'
            maven 'maven-3.9'
        }

        options {
            timestamps()
            disableConcurrentBuilds()
            buildDiscarder(logRotator(numToKeepStr: '20'))
        }

        stages {

            stage('Checkout') {
                steps {
                    checkout scm
                }
            }

            stage('Compile') {
                steps {
                    sh 'mvn -B -ntp clean compile'
                }
            }

            stage('Test') {
                steps {
                    sh 'mvn -B -ntp verify'
                }

                post {
                    always {
                        junit allowEmptyResults: true,
                              testResults: 'target/surefire-reports/*.xml'

                        junit allowEmptyResults: true,
                              testResults: 'target/failsafe-reports/*.xml'
                    }
                }
            }

            stage('Quality & Security') {
                steps {

                    withSonarQubeEnv('sonarqube') {
                        sh """
                            mvn -B -ntp sonar:sonar \
                            -Dsonar.projectKey=${config.sonarProjectKey}
                        """
                    }

                    timeout(time: 5, unit: 'MINUTES') {
                        waitForQualityGate abortPipeline: true
                    }

                    sh '''
                        mvn -B -ntp \
                        org.owasp:dependency-check-maven:check
                    '''
                }
            }

            stage('Package & Publish') {
                steps {
                    sh 'mvn -B -ntp deploy -DskipTests'

                    archiveArtifacts(
                        artifacts: 'target/*.jar',
                        fingerprint: true
                    )
                }
            }

            stage('Deploy') {

                when {
                    expression {
                        env.BRANCH_NAME == 'develop' ||
                        env.BRANCH_NAME.startsWith('release/')
                    }
                }

                steps {

                    script {

                        def jarFile = sh(
                            script: """
                                find target -maxdepth 1 \
                                -name '*.jar' \
                                ! -name '*-sources.jar' \
                                ! -name '*-javadoc.jar' \
                                | head -n 1
                            """,
                            returnStdout: true
                        ).trim()

                        if (!jarFile) {
                            error 'Spring Boot JAR not found'
                        }

                        dir('infra-as-code') {

                            git branch: 'main',
                                credentialsId: config.gitCredentialsId,
                                url: config.infraRepositoryUrl

                            withCredentials([
                                sshUserPrivateKey(
                                    credentialsId: 'ansible-ssh-credentials',
                                    keyFileVariable: 'SSH_KEY',
                                    usernameVariable: 'SSH_USER'
                                )
                            ]) {

                                sh """
                                    ansible-playbook \
                                    ${config.ansiblePlaybook} \
                                    -i ${config.ansibleInventory} \
                                    --private-key "\$SSH_KEY" \
                                    -u "\$SSH_USER" \
                                    -e service_name=${config.serviceName} \
                                    -e jar_source="\$WORKSPACE/${jarFile}"
                                """
                            }
                        }
                    }
                }
            }

            stage('Verify') {

                when {
                    expression {
                        env.BRANCH_NAME == 'develop' ||
                        env.BRANCH_NAME.startsWith('release/')
                    }
                }

                steps {
                    sh """
                        curl --fail \
                        --retry 5 \
                        --retry-delay 5 \
                        ${config.healthCheckUrl}
                    """
                }
            }
        }

        post {

            success {
                echo "Pipeline completed successfully: ${config.serviceName}"
            }

            failure {
                echo "Pipeline failed: ${config.serviceName}"
            }

            always {
                echo 'Pipeline execution finished.'
            }
        }
    }
}