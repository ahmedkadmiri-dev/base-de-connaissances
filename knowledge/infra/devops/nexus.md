# Artifact Management & Versioning

## 1. Définition

Un **Artifact Repository** est un système permettant de stocker, versionner et distribuer les artefacts logiciels produits lors du build.

Un artefact peut être :
- Bibliothèque Java (JAR).
- Application Java (WAR).
- Image Docker.
- Package npm ou Python.

Il centralise les composants logiciels et facilite leur partage et leur distribution dans les pipelines CI/CD.

## 2. Types de repositories

| Type | Rôle |
|---|---|
| Hosted | Stocke les artefacts internes produits par l'organisation. |
| Proxy | Récupère et met en cache les artefacts provenant de dépôts externes. |
| Group | Regroupe plusieurs repositories derrière une seule URL. |

## 3. Nexus Repository

**Sonatype Nexus Repository** est un gestionnaire de dépôts permettant d'héberger et de distribuer différents types d'artefacts.

Exemple d'organisation Maven :

| Repository | Type | Utilisation |
|---|---|---|
| `maven-releases` | Hosted | Versions stables. |
| `maven-snapshots` | Hosted | Versions de développement. |
| `maven-central-proxy` | Proxy | Cache de Maven Central. |
| `maven-public` | Group | Regroupe les dépôts précédents. |

Nexus permet également de gérer les images Docker, les packages npm et d'autres formats.

## 4. Artifact Versioning

Le versionnement permet d'identifier les différentes évolutions d'un artefact et de maîtriser les dépendances entre applications.

### Semantic Versioning (SemVer)

Convention de versionnement au format :

`MAJOR.MINOR.PATCH`

| Version | Signification |
|---|---|
| MAJOR | Changement incompatible. |
| MINOR | Nouvelle fonctionnalité compatible. |
| PATCH | Correction de bug compatible. |

Exemple : `2.4.1`

### Versions Maven

- **Release** : version stable, destinée à être immuable après publication.
- **Snapshot** : version de développement pouvant évoluer et être republiée.

Exemples :
- `1.0.0`
- `1.1.0`
- `1.2.0-SNAPSHOT`

## 5. Maven Coordinates

Chaque artefact Maven est identifié par trois éléments :

`groupId:artifactId:version`

Exemple :

`ma.company:common-library:1.0.0`

Ces coordonnées permettent d'identifier et de récupérer précisément une dépendance dans un repository.

## 6. Publication avec Maven et Nexus

Dans le `pom.xml` :

```xml
<distributionManagement>
    <repository>
        <id>nexus-releases</id>
        <url>https://nexus/repository/maven-releases/</url>
    </repository>

    <snapshotRepository>
        <id>nexus-snapshots</id>
        <url>https://nexus/repository/maven-snapshots/</url>
    </snapshotRepository>
</distributionManagement>
```

Publication :

```bash
mvn clean deploy
```

Maven sélectionne automatiquement le repository selon la version :
- `1.0.0` → Releases.
- `1.0.0-SNAPSHOT` → Snapshots.

Les identifiants d'accès sont configurés dans `settings.xml`.

## 7. Artifact Management dans la CI/CD

```text
Git Repository
      |
      v
  CI Pipeline
      |
      v
  Maven Build
      |
      v
  Tests / Package
      |
      v
  Nexus Repository
      |
      v
Deployment Pipeline
      |
      v
  DEV / UAT / PROD
```

L'artefact est construit et publié une seule fois, puis distribué dans les différents environnements sans reconstruction.

## 8. Bonnes pratiques

- Séparer Releases et Snapshots.
- Ne jamais modifier une Release déjà publiée.
- Utiliser des versions explicites.
- Appliquer Semantic Versioning.
- Associer les artefacts à un commit ou tag Git.
- Centraliser les dépendances via Nexus.
- Promouvoir le même artefact entre les environnements.

## 9. À retenir

- **Git** : versionne le code source.
- **Maven** : construit et package les applications.
- **Artifact Repository** : stocke et distribue les artefacts.
- **Nexus** : centralise les repositories.
- **Release** : version stable.
- **Snapshot** : version de développement.
- **CI/CD** : automatise la construction et la publication.

**Principe fondamental :** construire une seule fois, versionner, stocker et promouvoir le même artefact à travers les différents environnements.