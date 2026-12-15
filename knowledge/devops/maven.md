# Maven

## 1. Définition

**Apache Maven** est un outil de gestion de projet et d'automatisation du build Java.

Il permet de :
- Gérer les dépendances du projet.
- Compiler le code source.
- Exécuter les tests.
- Construire les artefacts (JAR, WAR).
- Publier les artefacts dans un repository.

Maven repose sur une configuration déclarative centralisée dans le fichier `pom.xml` (Project Object Model).

## 2. Concepts essentiels

| Concept | Définition |
|---|---|
| POM | Fichier XML décrivant le projet et sa configuration. |
| Dependency | Bibliothèque externe utilisée par le projet. |
| Repository | Dépôt de stockage des dépendances et artefacts. |
| Plugin | Extension exécutant des tâches du build. |
| Goal | Action exécutée par un plugin. |
| Lifecycle | Ensemble de phases organisées dans un ordre défini. |
| Artifact | Livrable généré par Maven (JAR, WAR...). |
| GroupId | Identifiant du groupe ou de l'organisation. |
| ArtifactId | Identifiant du projet ou de la bibliothèque. |
| Version | Version de l'artefact. |

## 3. Gestion des dépendances

Les dépendances sont déclarées dans la section `dependencies` du `pom.xml`.

### Exemple

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <version>3.3.11</version>
</dependency>
```

### Dependency Scope

Le `scope` définit à quelles étapes une dépendance est disponible.

| Scope | Compilation | Tests | Exécution | Description |
|---|---|---|---|---|
| `compile` | Oui | Oui | Oui | Scope par défaut. |
| `provided` | Oui | Oui | Non (fourni par l'environnement) | Dépendance fournie à l'exécution par le serveur ou l'environnement. |
| `runtime` | Non | Oui | Oui | Nécessaire uniquement à l'exécution. |
| `test` | Non | Oui | Non | Utilisée uniquement pour les tests. |
| `system` | Oui | Oui | Oui | Dépendance locale avec chemin explicite, déconseillée. |
| `import` | — | — | — | Permet d'importer un BOM dans `dependencyManagement`. |

### Dependency Management

`dependencyManagement` centralise les versions des dépendances sans les ajouter automatiquement au classpath du projet.

Il est notamment utilisé pour :
- Harmoniser les versions.
- Éviter les répétitions.
- Importer des BOM (Bill of Materials).

## 4. Maven Repository

Un Repository est un dépôt contenant les artefacts Maven.

Trois catégories :

- **Local Repository** : cache local situé généralement dans `~/.m2/repository`.
- **Central Repository** : dépôt public Maven Central.
- **Remote Repository** : dépôt distant privé ou public (Nexus, Artifactory...).

Lorsqu'une dépendance est demandée, Maven recherche d'abord dans son repository local, puis dans les repositories distants configurés si nécessaire.

## 5. Maven Lifecycle – Phases du Build

Un Lifecycle représente le cycle de vie de construction du projet.

### Phases principales

| Phase | Rôle |
|---|---|
| `validate` | Vérifie la validité du projet. |
| `compile` | Compile le code principal. |
| `test` | Compile et exécute les tests unitaires. |
| `package` | Génère le livrable JAR/WAR. |
| `verify` | Exécute les vérifications supplémentaires. |
| `install` | Installe l'artefact dans le repository local. |
| `deploy` | Publie l'artefact dans un repository distant. |

### Comprendre l'enchaînement

Les phases sont exécutées dans l'ordre.

```text
validate
   |
compile
   |
test
   |
package
   |
verify
   |
install
   |
deploy
```

Par exemple, `mvn package` exécute les phases précédentes jusqu'à `package`, et pas uniquement la génération du JAR.

## 6. Commandes Maven essentielles

| Commande | Rôle |
|---|---|
| `mvn clean` | Supprime le répertoire target. |
| `mvn validate` | Valide le projet. |
| `mvn compile` | Compile le code principal. |
| `mvn test` | Compile et exécute les tests. |
| `mvn package` | Génère le JAR/WAR. |
| `mvn verify` | Exécute les vérifications jusqu'à verify. |
| `mvn install` | Installe le livrable dans le repository local. |
| `mvn deploy` | Publie le livrable dans le repository distant. |
| `mvn clean install` | Nettoie, construit, teste et installe le livrable localement. |
| `mvn dependency:tree` | Affiche l'arbre des dépendances. |
| `mvn dependency:analyze` | Analyse l'utilisation des dépendances. |
| `mvn help:effective-pom` | Affiche le POM effectif. |

### Options utiles

```bash
# Ignorer l'exécution des tests
mvn package -DskipTests

# Ignorer la compilation ET l'exécution des tests
mvn package -Dmaven.test.skip=true

# Forcer la mise à jour des dépendances SNAPSHOT
mvn clean install -U

# Exécuter un profil Maven
mvn clean package -Pdev

# Exécuter avec davantage de logs
mvn clean install -X
```

**Différence importante :**
- `-DskipTests` : les tests ne sont pas exécutés, mais sont normalement compilés.
- `-Dmaven.test.skip=true` : la compilation et l'exécution des tests sont ignorées.

## 7. POM – Structure essentielle

| Élément | Responsabilité |
|---|---|
| `parent` | Hérite d'une configuration Maven. |
| `groupId` | Identifie l'organisation. |
| `artifactId` | Identifie le projet. |
| `version` | Version du projet. |
| `properties` | Centralise les propriétés. |
| `dependencies` | Déclare les dépendances. |
| `dependencyManagement` | Centralise les versions des dépendances. |
| `build` | Configure la construction. |
| `plugins` | Configure les plugins Maven. |
| `profiles` | Définit des configurations conditionnelles. |

## 8. Plugins Maven

Les plugins exécutent les tâches techniques du cycle de build.

| Plugin | Responsabilité |
|---|---|
| `maven-compiler-plugin` | Compilation Java. |
| `maven-surefire-plugin` | Exécution des tests unitaires. |
| `maven-failsafe-plugin` | Exécution des tests d'intégration. |
| `maven-jar-plugin` | Génération des JAR. |
| `maven-war-plugin` | Génération des WAR. |
| `maven-clean-plugin` | Nettoyage du répertoire target. |
| `maven-deploy-plugin` | Publication des artefacts. |
| `spring-boot-maven-plugin` | Packaging et exécution des applications Spring Boot. |

## 9. À retenir – Vision Tech Lead

- **POM** : décrit le projet et ses règles de construction.
- **Dependencies** : bibliothèques nécessaires au projet.
- **Scopes** : déterminent la disponibilité des dépendances selon les phases.
- **Repositories** : stockent et distribuent les artefacts.
- **Plugins** : exécutent les tâches techniques.
- **Lifecycle** : organise les phases de construction.
- **Artifact** : livrable produit par le build.
- **Dependency Management** : garantit la cohérence des versions.
- **Profiles** : permettent d'adapter la configuration selon l'environnement.

**Principe fondamental :** Maven standardise le processus de construction d'un projet Java, de la gestion des dépendances jusqu'à la génération et la distribution de son livrable.