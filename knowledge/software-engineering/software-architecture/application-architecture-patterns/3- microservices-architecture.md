# Microservices Architecture

## Définition
Architecture qui consiste à décomposer une application en microservices indépendants, organisés autour de domaines métier et de sous-domaines (Bounded Contexts).

Chaque microservice possède un périmètre fonctionnel précis, une responsabilité métier autonome et peut être développé, déployé et mis à l'échelle indépendamment.

## Principes fondamentaux

- **Domain-Driven Design (DDD)** : découpage par domaines et sous-domaines métier.
- **Bounded Context** : délimitation explicite du périmètre fonctionnel et du modèle métier d'un service.
- **Single Responsibility** : chaque microservice porte une responsabilité métier cohérente.
- **Database per Service** : chaque service maîtrise ses propres données.
- **Independent Deployment** : déploiement indépendant des services.
- **Loose Coupling** : communication via des contrats et interfaces définis.
- **Autonomous Services** : autonomie technique et fonctionnelle.

## Composants de l'écosystème

| Composant | Responsabilité |
|---|---|
| API Gateway | Point d'entrée unique, routage et sécurisation des requêtes. |
| Service Discovery | Découverte dynamique des instances des microservices. |
| Service Registry | Registre des services disponibles. |
| Config Server | Centralisation et distribution des configurations. |
| Load Balancer | Répartition de la charge entre les instances. |
| Message Broker | Communication asynchrone entre les services (Kafka, RabbitMQ). |
| Identity Provider | Authentification et gestion des identités (Keycloak). |
| Observability | Centralisation des logs, métriques et traces. |

## Communication inter-services

- **Synchrone** : REST, gRPC.
- **Asynchrone** : événements et messages via un Message Broker.

## À retenir

Une architecture microservices repose sur des services autonomes, découpés par périmètre métier, accompagnés de composants d'infrastructure assurant leur communication, leur configuration, leur découverte, leur sécurité et leur supervision.