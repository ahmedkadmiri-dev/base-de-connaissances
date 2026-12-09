# N-Tier Architecture (Architecture en couches)

## Définition
Architecture qui organise une application en couches, chacune ayant une responsabilité distincte. Chaque couche délègue les traitements à la couche inférieure.

## Couches principales

### 1. Presentation Layer (Couche présentation)
- Point d'entrée de l'application.
- Reçoit les requêtes et retourne les réponses.
- Exemples : REST Controller, GraphQL Controller.

### 2. Business Layer (Couche métier)
- Contient les règles et traitements métier.
- Coordonne les opérations métier.
- Exemples : Services, Domain Services.

### 3. Orchestration Layer (Couche orchestration)
- Coordonne plusieurs services ou traitements pour réaliser un processus métier.
- Gère l'enchaînement des opérations.
- Exemple : Application Service, Workflow Orchestrator.

### 4. Data Access Layer (Couche accès aux données)
- Gère la lecture et l'écriture des données.
- Masque les détails d'accès aux bases de données.
- Exemples : Repository, DAO.

### 5. Integration Layer (Couche intégration)
- Gère les communications avec les systèmes externes.
- Encapsule les appels aux API, services et systèmes tiers.
- Exemples : REST Client, WebClient, Feign Client, Adapter.

## Flux de fonctionnement

`Presentation → Orchestration → Business → Data Access / Integration`

## Principes fondamentaux

- **Separation of Concerns (SoC)** : chaque couche possède une responsabilité précise.
- **Low Coupling** : limiter les dépendances entre les couches.
- **High Cohesion** : regrouper les responsabilités liées.
- **Dependency Direction** : respecter le sens des dépendances.