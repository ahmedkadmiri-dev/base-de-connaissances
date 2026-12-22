# Docker

## 1. Définition

**Docker** est une plateforme de conteneurisation permettant de construire, distribuer et exécuter des applications dans des environnements isolés appelés conteneurs.

Un conteneur embarque une application et ses dépendances tout en partageant le noyau (Kernel) du système d'exploitation hôte.

**Objectifs :**
- Portabilité des applications.
- Isolation des environnements.
- Reproductibilité des déploiements.
- Optimisation des ressources.
- Simplification de la distribution et de l'exécution des applications.

## 2. Architecture et composants Docker

### Docker Host

Machine physique ou virtuelle sur laquelle Docker Engine est installé et exécuté.

Elle héberge les images, conteneurs, volumes et réseaux Docker.

### Docker Engine

Moteur responsable de la construction et de l'exécution des conteneurs.

Il comprend trois composants principaux :

- **Docker Daemon (`dockerd`)** : service responsable de la gestion des images, conteneurs, volumes et réseaux.
- **Docker CLI (`docker`)** : interface en ligne de commande permettant d'interagir avec Docker.
- **Docker API** : interface de communication entre les clients et le daemon.

### Docker Image

Modèle immuable contenant le système de fichiers, les dépendances et les instructions nécessaires à l'exécution d'une application.

Une image est utilisée pour créer des conteneurs.

### Docker Container

Instance exécutable d'une image Docker.

Un conteneur possède un environnement isolé et son propre cycle de vie : création, démarrage, arrêt et suppression.

### Docker Registry

Service de stockage et de distribution des images Docker.

Deux catégories :
- **Public Registry** : accessible publiquement.
- **Private Registry** : réservé à une organisation ou à des utilisateurs autorisés.

### Docker Hub

Registry public proposé par Docker. Il permet de rechercher, télécharger et publier des images.

Il constitue le registre par défaut lorsque aucun autre registry n'est spécifié.

### Dockerfile

Fichier déclaratif contenant les instructions nécessaires à la construction d'une image Docker.

### Docker Compose

Outil permettant de définir et d'exécuter plusieurs conteneurs à partir d'un fichier YAML.

Il centralise la configuration des services, réseaux, volumes et dépendances.

## 3. Comprendre le fonctionnement global

```text
          Docker Registry
             (Docker Hub)
                  |
             Pull / Push
                  |
                  v
+--------------------------------+
|          Docker Host           |
|                                |
|       +----------------+       |
|       | Docker Engine  |       |
|       |                |       |
|       | Docker Daemon  |       |
|       +----------------+       |
|                ^               |
|                | Docker API    |
|                |               |
|       +----------------+       |
|       |   Docker CLI   |       |
|       +----------------+       |
|                                |
|    Images    Containers        |
|    Volumes   Networks          |
+--------------------------------+
```

**Flux de fonctionnement :**

1. Le développeur écrit un Dockerfile.
2. Docker Engine construit une image avec `docker build`.
3. L'image peut être publiée dans un Registry avec `docker push`.
4. Une autre machine récupère l'image avec `docker pull`.
5. Docker crée et démarre un conteneur avec `docker run`.

## 4. Dockerfile – Construction d'une image

### Définition

Le Dockerfile est un fichier texte contenant une succession d'instructions permettant de construire une image Docker.

Il définit :
- L'image de base.
- L'environnement d'exécution.
- Les fichiers à embarquer.
- Les dépendances nécessaires.
- La configuration.
- La commande de démarrage.

### Instructions principales

| Instruction | Rôle |
|---|---|
| `FROM` | Définit l'image de base. |
| `WORKDIR` | Définit le répertoire de travail. |
| `COPY` | Copie des fichiers dans l'image. |
| `ADD` | Copie des fichiers avec des fonctionnalités supplémentaires. |
| `RUN` | Exécute une commande pendant le build. |
| `ENV` | Définit une variable d'environnement. |
| `ARG` | Définit un argument disponible pendant le build. |
| `EXPOSE` | Documente le port utilisé par l'application. |
| `CMD` | Définit la commande par défaut. |
| `ENTRYPOINT` | Définit le processus principal du conteneur. |
| `USER` | Définit l'utilisateur d'exécution. |

### Exemple : Dockerfile Java

```dockerfile
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/application.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
```

**Lecture :**
- `FROM` : utilise un environnement Java 21 Runtime.
- `WORKDIR` : définit `/app` comme répertoire de travail.
- `COPY` : embarque le JAR.
- `EXPOSE` : documente le port applicatif.
- `ENTRYPOINT` : démarre l'application Java.

### Multi-stage Build

Technique permettant de séparer la construction de l'application de son environnement final d'exécution.

L'objectif est de ne conserver dans l'image finale que les éléments nécessaires à l'exécution.

```dockerfile
# Stage 1 : Build
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Stage 2 : Runtime
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
```

**Avantages :**
- Réduction de la taille de l'image finale.
- Séparation des responsabilités Build / Runtime.
- Absence des outils de compilation dans l'image finale.
- Réduction de la surface d'attaque.

### Bonnes pratiques

- Privilégier les images légères et maintenues.
- Fixer les versions des images de base.
- Utiliser le multi-stage build.
- Optimiser l'ordre des instructions pour exploiter le cache Docker.
- Ne jamais intégrer de secrets dans une image.
- Utiliser un utilisateur non privilégié.
- Ajouter un `.dockerignore` pour exclure les fichiers inutiles.
- Distinguer les paramètres de construction (`ARG`) des paramètres d'exécution (`ENV`).

## 5. Docker Compose – Gestion multi-conteneurs

### Définition

Docker Compose est un outil permettant de définir et d'exécuter une application composée de plusieurs services à partir d'un fichier YAML (`compose.yaml`).

Il permet de centraliser la configuration des conteneurs, réseaux, volumes et dépendances.

### Composants principaux

| Élément | Rôle |
|---|---|
| `services` | Déclare les services à exécuter. |
| `image` | Définit l'image Docker à utiliser. |
| `build` | Définit la construction d'une image depuis un Dockerfile. |
| `ports` | Configure le mapping des ports. |
| `environment` | Définit les variables d'environnement. |
| `volumes` | Définit les montages et la persistance des données. |
| `networks` | Définit les réseaux de communication. |
| `depends_on` | Définit les dépendances entre services. |
| `healthcheck` | Définit un contrôle de santé. |

### Exemple : Docker Compose

```yaml
services:
  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      SPRING_PROFILES_ACTIVE: local
    depends_on:
      - db

  db:
    image: postgres:16
    environment:
      POSTGRES_DB: application
      POSTGRES_USER: app
      POSTGRES_PASSWORD: app
    ports:
      - "5432:5432"
    volumes:
      - postgres-data:/var/lib/postgresql/data

volumes:
  postgres-data:
```

**Principes à retenir :**
- Chaque service représente un conteneur ou un ensemble de conteneurs répliqués.
- Les services communiquent entre eux via le réseau Docker Compose.
- Le nom du service sert de nom DNS interne.
- Les volumes permettent de conserver les données.
- Les variables d'environnement permettent de configurer les services.

### Docker Compose vs Dockerfile

| Dockerfile | Docker Compose |
|---|---|
| Construit une image. | Définit un environnement multi-services. |
| Décrit les instructions de construction. | Décrit les services et leurs interactions. |
| Produit une image. | Permet de démarrer et gérer les services. |

## 6. Mapping des ports et des volumes

### Port Mapping

Permet de rendre accessible un port du conteneur depuis la machine hôte.

Syntaxe :

```bash
docker run -p PORT_HOST:PORT_CONTAINER nginx
```

Exemple :

```bash
docker run -d -p 8080:80 nginx
```

Le port `8080` du Host redirige vers le port `80` du conteneur.

### Volume Mapping

Permet de partager des fichiers ou de persister les données indépendamment du cycle de vie du conteneur.

Deux mécanismes principaux :

**Bind Mount** : associe un répertoire du Host à un répertoire du conteneur.

```bash
docker run -v /host/config:/etc/nginx nginx
```

**Named Volume** : volume géré par Docker.

```bash
docker volume create app-data

docker run -v app-data:/var/lib/app nginx
```

## 7. Commandes Docker essentielles

### Construction et distribution

| Commande | Rôle |
|---|---|
| `docker build -t app:1.0 .` | Construit une image. |
| `docker images` | Liste les images locales. |
| `docker pull nginx` | Télécharge une image. |
| `docker push user/app:1.0` | Publie une image. |
| `docker login` | Authentification au Registry. |
| `docker tag app:1.0 user/app:1.0` | Ajoute un tag à une image. |
| `docker rmi app:1.0` | Supprime une image. |

### Gestion des conteneurs

| Commande | Rôle |
|---|---|
| `docker run nginx` | Crée et démarre un conteneur. |
| `docker ps` | Liste les conteneurs actifs. |
| `docker ps -a` | Liste tous les conteneurs. |
| `docker start app` | Démarre un conteneur arrêté. |
| `docker stop app` | Arrête un conteneur. |
| `docker restart app` | Redémarre un conteneur. |
| `docker rm app` | Supprime un conteneur. |
| `docker exec -it app sh` | Ouvre un terminal dans le conteneur. |
| `docker logs -f app` | Consulte les logs. |
| `docker inspect app` | Consulte les informations détaillées. |

### Gestion des volumes et réseaux

```bash
docker volume ls
docker volume create app-data
docker volume inspect app-data
docker volume rm app-data

docker network ls
docker network create app-network
docker network inspect app-network
```

### Commandes Docker Compose

```bash
# Démarrer les services
docker compose up -d

# Construire les images et démarrer
docker compose up -d --build

# Arrêter les services
docker compose stop

# Arrêter et supprimer les conteneurs
docker compose down

# Consulter les logs
docker compose logs -f

# Lister les services
docker compose ps
```

## 8. Concepts complémentaires

| Concept | Définition |
|---|---|
| Docker Network | Réseau permettant la communication entre conteneurs. |
| Docker Volume | Mécanisme de persistance des données. |
| Docker Layer | Couche constituant une image Docker. |
| Image Tag | Version ou identifiant d'une image. |
| Container Runtime | Composant responsable de l'exécution des conteneurs. |
| `.dockerignore` | Exclut certains fichiers du contexte de construction. |
| Docker Desktop | Application fournissant un environnement Docker sur Windows et macOS. |
| Alpine | Distribution Linux légère souvent utilisée comme image de base. |

## 9. Vision Tech Lead : points de maîtrise

Un Tech Lead doit comprendre les décisions architecturales liées à Docker :

- **Images** : choix des images de base, versions, taille et maintenance.
- **Dockerfile** : qualité, sécurité et reproductibilité des builds.
- **Configuration** : séparation entre image et configuration d'exécution.
- **Persistance** : choix entre stockage éphémère, Bind Mount et Named Volume.
- **Réseau** : communication et exposition des services.
- **Sécurité** : gestion des secrets, privilèges et vulnérabilités des images.
- **Industrialisation** : construction, versionnement et publication des images via CI/CD.
- **Environnements** : cohérence entre développement, intégration et production.

### Distinction des outils

- **Docker** : plateforme de conteneurisation.
- **Docker Engine** : moteur d'exécution.
- **Dockerfile** : construction d'une image.
- **Docker Compose** : définition et exécution de plusieurs services.
- **Docker Hub / Registry** : stockage et distribution des images.
- **Kubernetes** : orchestration de conteneurs à grande échelle.