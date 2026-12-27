# Configuration Jenkins – Environnement CI/CD Spring Boot

## Objectif

Configurer Jenkins pour exécuter les pipelines CI/CD des microservices Spring Boot.

### Architecture

- **GitLab** : hébergement du code source et déclenchement des pipelines.
- **Jenkins** : orchestration des pipelines.
- **Shared Library** : centralisation de la logique CI/CD.
- **SonarQube** : analyse de la qualité du code.
- **Nexus** : stockage des artefacts Maven.
- **Ansible** : déploiement sur les serveurs Linux distants.

---

## 1. Configurer le JDK et Maven

### 1.1 Configurer le JDK

1. Ouvrir Jenkins.
2. Aller dans **Manage Jenkins → Tools**.
3. Rechercher **JDK installations**.
4. Cliquer sur **Add JDK**.
5. Renseigner :
   - Name : `jdk21`
   - JAVA_HOME : chemin d'installation du JDK 21 sur l'agent Jenkins.
6. Désactiver l'installation automatique si le JDK est déjà installé sur l'agent.
7. Cliquer sur **Save**.

### 1.2 Configurer Maven

1. Aller dans **Manage Jenkins → Tools**.
2. Rechercher **Maven installations**.
3. Cliquer sur **Add Maven**.
4. Renseigner :
   - Name : `maven-3.9`
   - Version : Maven 3.9.x.
5. Configurer l'installation automatique ou le chemin Maven existant.
6. Cliquer sur **Save**.

---

## 2. Configurer GitLab

### 2.1 Installer les plugins

Dans **Manage Jenkins → Plugins → Available plugins**, installer :

- Git
- GitLab Branch Source
- GitLab API Plugin
- Pipeline: Multibranch

Redémarrer Jenkins si nécessaire.

### 2.2 Ajouter les credentials GitLab

1. Aller dans **Manage Jenkins → Credentials**.
2. Sélectionner le domaine approprié, généralement **Global**.
3. Cliquer sur **Add Credentials**.
4. Renseigner :
   - Kind : `Username with password`
   - Username : utilisateur ou compte technique GitLab.
   - Password : token d'accès GitLab.
   - ID : `gitlab-credentials`.
5. Cliquer sur **Create**.

Le token doit disposer des permissions nécessaires à la lecture du dépôt et à la découverte des branches.

### 2.3 Configurer le serveur GitLab

1. Aller dans **Manage Jenkins → System**.
2. Rechercher la section GitLab.
3. Ajouter une connexion :
   - Connection name : `gitlab`
   - GitLab host URL : URL de ton instance GitLab.
   - Credentials : token GitLab.
4. Cliquer sur **Test Connection** si disponible.
5. Enregistrer.

---

## 3. Configurer le webhook GitLab

### 3.1 Préparer Jenkins

1. Vérifier que le plugin GitLab Branch Source est installé.
2. Vérifier que Jenkins est accessible depuis GitLab.
3. Vérifier que l'URL de webhook correspond au mécanisme de déclenchement fourni par le plugin et la configuration retenue.

### 3.2 Configurer GitLab

Dans le projet GitLab :

1. Aller dans **Settings → Webhooks**.
2. Ajouter l'URL de webhook Jenkins.
3. Configurer le secret si le mécanisme utilisé le prend en charge.
4. Activer les événements nécessaires :
   - Push events.
   - Merge request events.
5. Enregistrer.
6. Tester le webhook.

**Résultat attendu :** un push ou une Merge Request déclenche la détection des changements par Jenkins.

---

## 4. Configurer SonarQube

### 4.1 Installer le plugin

1. Aller dans **Manage Jenkins → Plugins → Available plugins**.
2. Rechercher **SonarQube Scanner for Jenkins**.
3. Installer le plugin.

### 4.2 Ajouter le token SonarQube

1. Aller dans **Manage Jenkins → Credentials**.
2. Cliquer sur **Add Credentials**.
3. Renseigner :
   - Kind : `Secret text`
   - Secret : token généré dans SonarQube.
   - ID : `sonarqube-token`.
4. Enregistrer.

### 4.3 Déclarer le serveur SonarQube

1. Aller dans **Manage Jenkins → System**.
2. Rechercher **SonarQube installations**.
3. Cliquer sur **Add SonarQube**.
4. Renseigner :
   - Name : `sonarqube`
   - Server URL : URL du serveur SonarQube.
   - Server authentication token : `sonarqube-token`.
5. Enregistrer.

### 4.4 Configurer le webhook SonarQube

Dans SonarQube :

1. Aller dans **Administration → Configuration → Webhooks**.
2. Cliquer sur **Create**.
3. Renseigner l'URL :

   `https://<jenkins-url>/sonarqube-webhook/`

4. Enregistrer.

Ce webhook permet à Jenkins de récupérer le résultat du Quality Gate.

---

## 5. Configurer Nexus

### 5.1 Créer les repositories Maven

Dans Nexus Repository Manager :

Créer ou vérifier les repositories suivants :

- `maven-releases` : artefacts des versions stables.
- `maven-snapshots` : artefacts des versions de développement.
- `maven-public` : groupe regroupant les repositories Maven nécessaires.

### 5.2 Ajouter les credentials Nexus

1. Aller dans **Manage Jenkins → Credentials**.
2. Cliquer sur **Add Credentials**.
3. Renseigner :
   - Kind : `Username with password`
   - Username : utilisateur Nexus.
   - Password : mot de passe ou secret associé.
   - ID : `nexus-credentials`.
4. Enregistrer.

### 5.3 Configurer Maven

Sur l'agent Jenkins, configurer le fichier Maven `settings.xml` avec les identifiants correspondant aux IDs définis dans le `pom.xml`.

Exemple :

```xml
<servers>
    <server>
        <id>nexus-releases</id>
        <username>nexus-user</username>
        <password>${env.NEXUS_PASSWORD}</password>
    </server>

    <server>
        <id>nexus-snapshots</id>
        <username>nexus-user</username>
        <password>${env.NEXUS_PASSWORD}</password>
    </server>
</servers>
```

Les valeurs sensibles doivent être injectées de manière sécurisée, et non stockées en clair dans le dépôt Git.

Le `pom.xml` doit déclarer les repositories de publication dans `distributionManagement`.

---

## 6. Configurer Ansible et SSH

### 6.1 Préparer l'agent Jenkins

L'agent qui exécute le pipeline doit disposer de :

- Ansible installé.
- Client SSH.
- Accès réseau au serveur Linux distant.
- Accès au repository `infra-as-code`.

### 6.2 Préparer le serveur Linux

Sur le serveur distant :

1. Créer un utilisateur dédié au déploiement, par exemple `deploy`.
2. Installer Java 21.
3. Configurer les droits nécessaires sur le répertoire de déploiement.
4. Autoriser l'utilisateur à exécuter les opérations nécessaires via sudo.
5. Configurer l'accès SSH depuis l'agent Jenkins.

### 6.3 Ajouter la clé SSH dans Jenkins

1. Aller dans **Manage Jenkins → Credentials**.
2. Cliquer sur **Add Credentials**.
3. Renseigner :
   - Kind : `SSH Username with private key`
   - Username : `deploy`
   - Private Key : clé privée SSH du compte de déploiement.
   - ID : `ansible-ssh-credentials`.
4. Enregistrer.

### 6.4 Vérifier la connexion

Depuis l'agent Jenkins, vérifier :

```bash
ssh deploy@<SERVER_IP>
```

Puis vérifier qu'Ansible est opérationnel :

```bash
ansible --version
```

Le pipeline devra utiliser les credentials SSH pour exécuter le playbook sur les serveurs définis dans l'inventaire.

---

## 7. Configurer la Shared Library Jenkins

La Shared Library centralise les étapes communes aux microservices.

### 7.1 Déclarer la bibliothèque

1. Aller dans **Manage Jenkins → System**.
2. Rechercher **Global Pipeline Libraries**.
3. Cliquer sur **Add**.
4. Renseigner :
   - Name : `infra-as-code`
   - Default version : `main`
   - Load implicitly : désactivé.
   - Allow default version to be overridden : activé.
5. Dans **Retrieval Method**, sélectionner **Modern SCM**.
6. Sélectionner **Git**.
7. Renseigner :
   - Project Repository : URL GitLab du repository `infra-as-code`.
   - Credentials : `gitlab-credentials`.
8. Enregistrer.

Le repository doit contenir :

```text
infra-as-code/
└── vars/
    └── springBootPipeline.groovy
```

---

## 8. Configurer le job Multibranch Pipeline

### 8.1 Créer le job

1. Depuis le tableau de bord Jenkins, cliquer sur **New Item**.
2. Saisir `opportunity-service`.
3. Sélectionner **Multibranch Pipeline**.
4. Cliquer sur **OK**.

### 8.2 Configurer la source GitLab

Dans **Branch Sources** :

1. Ajouter une source GitLab.
2. Sélectionner les credentials GitLab.
3. Renseigner l'URL du repository `opportunity-service`.
4. Activer la découverte des branches.
5. Configurer la découverte des Merge Requests selon la stratégie souhaitée.

### 8.3 Configurer le Jenkinsfile

Dans **Build Configuration** :

- Mode : `by Jenkinsfile`.
- Script Path : `Jenkinsfile`.

Le Jenkinsfile doit être présent à la racine du repository du microservice.

### 8.4 Enregistrer et scanner

1. Cliquer sur **Save**.
2. Ouvrir le job.
3. Cliquer sur **Scan Multibranch Pipeline Now**.
4. Vérifier que Jenkins détecte les branches.

---

## 9. Vérification finale

| Composant | Vérification attendue |
|---|---|
| JDK | JDK 21 détecté |
| Maven | Maven 3.9.x disponible |
| GitLab | Connexion au repository fonctionnelle |
| Webhook | Événements reçus par Jenkins |
| SonarQube | Analyse et Quality Gate fonctionnels |
| Nexus | Publication Maven fonctionnelle |
| Ansible | Connexion SSH au serveur Linux fonctionnelle |
| Shared Library | `springBootPipeline.groovy` chargée |
| Multibranch Pipeline | Branches détectées et Jenkinsfile reconnu |

### Identifiants Jenkins à prévoir

| Credential ID | Type |
|---|---|
| `gitlab-credentials` | Username with password |
| `sonarqube-token` | Secret text |
| `nexus-credentials` | Username with password |
| `ansible-ssh-credentials` | SSH Username with private key |

**Résultat attendu :** Jenkins est configuré pour récupérer le code depuis GitLab, exécuter les contrôles qualité, publier les artefacts dans Nexus et déployer les microservices sur les serveurs Linux avec Ansible.