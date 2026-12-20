# MinIO

## Définition
MinIO est un système de stockage d'objets (Object Storage) open source, compatible avec l'API Amazon S3, permettant de stocker et gérer des fichiers de manière distribuée et scalable.

## Concepts clés
- **Object Storage** : stockage des données sous forme d'objets.
- **Bucket** : conteneur logique regroupant des objets.
- **Object** : fichier stocké avec ses métadonnées et son contenu.
- **S3 API** : interface standard permettant l'accès et la manipulation des objets.
- **Access Key / Secret Key** : identifiants d'authentification.
- **Policy** : règles de contrôle d'accès aux buckets et aux objets.

## Fonctionnalités
- Stockage et récupération de fichiers.
- Gestion des buckets et des objets.
- Contrôle d'accès et authentification.
- Versioning des objets.
- Réplication des données.
- Chiffrement des données.
- Scalabilité et haute disponibilité.

## Intégration Spring Boot
- Utilisation du SDK MinIO Java.
- Configuration du client MinIO.
- Upload et téléchargement des fichiers.
- Suppression et consultation des objets.

## Cas d'utilisation
- Stockage de documents et pièces jointes.
- Gestion des fichiers utilisateurs.
- Archivage de documents.
- Stockage de fichiers générés par des traitements batch.