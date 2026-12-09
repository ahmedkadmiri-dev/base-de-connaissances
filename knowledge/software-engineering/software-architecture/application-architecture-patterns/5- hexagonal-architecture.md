# Hexagonal Architecture (Ports & Adapters)

## Définition
Architecture qui consiste à isoler le domaine métier des dépendances techniques externes grâce à des Ports et des Adapters.

## Composants

- **Domain (Cœur métier)** : contient les règles et la logique métier.
- **Ports** : interfaces définissant les interactions entre le domaine et l'extérieur.
- **Adapters** : implémentations techniques des ports permettant de communiquer avec les systèmes externes.

## Types de Ports

- **Inbound Ports (Driving)** : définissent les opérations que l'application expose.
- **Outbound Ports (Driven)** : définissent les dépendances externes nécessaires à l'application.

## Types d'Adapters

- **Inbound Adapters** : déclenchent les traitements via les ports entrants (REST Controller, Kafka Listener).
- **Outbound Adapters** : implémentent les ports sortants (Repository JPA, REST Client, Kafka Producer).

## Principes fondamentaux

- **Dependency Inversion** : le domaine ne dépend pas des technologies externes.
- **Isolation métier** : les règles métier sont indépendantes de l'infrastructure.
- **Testabilité** : le domaine peut être testé sans dépendances techniques.
- **Interchangeabilité** : les adapters peuvent être remplacés sans modifier le cœur métier.

## Flux de fonctionnement

- **Entrant** : Inbound Adapter → Inbound Port → Domain.
- **Sortant** : Domain / Application → Outbound Port → Outbound Adapter.

## À retenir
Le domaine métier est au centre de l'architecture. Les dépendances techniques sont isolées derrière des interfaces (Ports) et des implémentations (Adapters).