# Software Engineering — Glossary

Glossaire technique organisé par domaine de compétences, avec les
appellations en anglais et les définitions en français.

## 1. Function & Method Classification

### 1.1. By Role — Selon la responsabilité

| Appellation | Définition                                               |
|-------------|----------------------------------------------------------|
| Command     | Exécuter une action ou modifier un état                  |
| Query       | Consulter des données sans modifier l’état métier        |
| Predicate   | Évaluer une condition et retourner un booléen            |
| Validator   | Vérifier la validité des données                         |
| Handler     | Prendre en charge un traitement                          |
| Listener    | Écouter un événement et y réagir                         |
| Callback    | Être invoquée en réponse à une opération ou un événement |
| Hook        | Intervenir à un point d’extension prédéfini              |
| Fallback    | Fournir un traitement alternatif en cas d’échec          |
| Helper      | Assister un traitement spécifique                        |
| Utility     | Fournir un traitement générique réutilisable             |
| Mapper      | Convertir un objet vers un autre modèle                  |
| Transformer | Transformer des données                                  |
| Converter   | Convertir un type ou un format                           |
| Factory     | Créer et retourner un objet                              |
| Accessor    | Accéder à une donnée                                     |
| Mutator     | Modifier une donnée ou un état                           |
| Initializer | Initialiser un objet ou une ressource                    |
| Cleanup     | Nettoyer ou libérer des ressources                       |
| Resolver    | Résoudre une valeur ou identifier une ressource          |
| Filter      | Sélectionner ou exclure des éléments                     |
| Reducer     | Combiner plusieurs valeurs en un résultat                |
| Comparator  | Comparer deux éléments                                   |
| Recovery    | Restaurer un état après une défaillance                  |
| Compensator | Compenser les effets d’une opération précédente          |

### 1.2. By Distributed System Role — Selon le rôle distribué

| Appellation           | Définition                                                                                                       |
|-----------------------|------------------------------------------------------------------------------------------------------------------|
| Orchestrator          | Coordonne centralement les étapes d’un processus métier dans une orchestration                                   |
| Publisher / Producer  | Publie des événements ou des commandes dans une chorégraphie ou une orchestration asynchrone                     |
| Consumer / Subscriber | Reçoit et consomme des messages dans une chorégraphie ou une orchestration asynchrone                            |
| Dispatcher            | Distribue les messages ou traitements vers les composants appropriés dans une orchestration ou chorégraphie      |
| Projector             | Actualise un modèle de lecture à partir d’événements dans une architecture Event Sourcing / CQRS                 |
| Scheduler             | Déclenche des traitements selon une planification, indépendamment du mode de coordination                        |
| Poller                | Interroge périodiquement une source de données, notamment dans Transactional Outbox                              |
| Aggregator            | Regroupe plusieurs résultats, notamment dans une orchestration ou un BFF                                         |
| Client                | Communique avec un système distant, notamment dans une orchestration synchrone ou une consultation interservices |

Ces appellations peuvent désigner des méthodes ou des composants
entiers. Publisher et Consumer ne sont pas exclusivement réservés à la
chorégraphie.

### 1.3. By Behavior — Selon le comportement

| Appellation                | Définition                                                       |
|----------------------------|------------------------------------------------------------------|
| Pure Function              | Même entrée, même résultat, sans effet de bord                   |
| Impure Function            | Produit des effets de bord ou dépend d’un état externe variable  |
| Deterministic Function     | Produit le même résultat pour les mêmes entrées                  |
| Non-Deterministic Function | Peut produire des résultats différents pour les mêmes entrées    |
| Idempotent Function        | Plusieurs exécutions produisent le même effet qu’une seule       |
| Non-Idempotent Function    | Plusieurs exécutions peuvent produire des effets supplémentaires |
| Recursive Function         | S’appelle elle-même directement ou indirectement                 |
| Higher-Order Function      | Reçoit ou retourne une fonction                                  |
| First-Order Function       | Ne reçoit ni ne retourne de fonction                             |
| Memoized Function          | Réutilise les résultats précédemment mis en cache                |

### 1.4. By Execution Model — Selon le mode d’exécution

| Appellation  | Définition                                                        |
|--------------|-------------------------------------------------------------------|
| Synchronous  | L’appelant attend l’achèvement du traitement                      |
| Asynchronous | L’appelant peut poursuivre avant l’achèvement du traitement       |
| Blocking     | Immobilise le thread appelant pendant l’attente                   |
| Non-Blocking | N’immobilise pas le thread appelant pendant l’attente             |
| Sequential   | Exécute les traitements successivement                            |
| Concurrent   | Permet à plusieurs traitements de progresser sur une même période |
| Parallel     | Exécute plusieurs traitements simultanément                       |
| Lazy         | Diffère l’évaluation jusqu’à son utilisation                      |
| Eager        | Effectue l’évaluation immédiatement                               |

### 1.5. By Functional Signature — Selon les entrées et sorties

| Interface fonctionnelle Java | Entrée | Sortie  |
|------------------------------|--------|---------|
| Function\<T,R\>              | T      | R       |
| Predicate                    | T      | boolean |
| Consumer                     | T      | void    |
| Supplier                     | Aucune | T       |
| UnaryOperator                | T      | T       |
| BinaryOperator               | T, T   | T       |
| BiFunction\<T,U,R\>          | T, U   | R       |
| BiPredicate\<T,U\>           | T, U   | boolean |
| BiConsumer\<T,U\>            | T, U   | void    |

### 1.6. By Declaration — Selon la déclaration Java

| Appellation         | Définition                                                 |
|---------------------|------------------------------------------------------------|
| Static Method       | Appartient à la classe plutôt qu’à une instance            |
| Instance Method     | Est associée à une instance                                |
| Abstract Method     | Déclarée sans implémentation                               |
| Concrete Method     | Possède une implémentation                                 |
| Default Method      | Méthode d’interface avec une implémentation par défaut     |
| Final Method        | Ne peut pas être redéfinie ou masquée dans une sous-classe |
| Native Method       | Implémentée en dehors du langage Java                      |
| Synchronized Method | Utilise un verrou intrinsèque pour son exécution           |
| Generic Method      | Déclare ses propres paramètres de types génériques         |
| Varargs Method      | Accepte un nombre variable d’arguments                     |

### 1.7. By Object-Oriented Mechanism — Selon les mécanismes POO

| Appellation       | Définition                                         |
|-------------------|----------------------------------------------------|
| Overloaded Method | Méthode de même nom avec des paramètres différents |
| Overridden Method | Redéfinition d’une méthode héritée                 |
| Inherited Method  | Méthode héritée d’une classe ou d’une interface    |

### 1.8. By Visibility — Selon la visibilité

| Appellation            | Modificateur               |
|------------------------|----------------------------|
| Public Method          | public                     |
| Private Method         | private                    |
| Protected Method       | protected                  |
| Package-Private Method | Aucun modificateur d’accès |

### 1.9. By Reusability — Selon le périmètre de réutilisation

| Appellation     | Responsabilité                                      |
|-----------------|-----------------------------------------------------|
| Business Method | Exécuter une responsabilité métier                  |
| Helper Method   | Assister un traitement spécifique                   |
| Utility Method  | Fournir un traitement générique réutilisable        |
| Shared Method   | Mutualiser un traitement entre plusieurs composants |

Ces classifications sont complémentaires et non exclusives. Une méthode
peut être simultanément Predicate, Helper, Pure, Deterministic,
Synchronous, Static et Private.

## 2. Software Architecture Terminology

| Terme                               | Définition                                                                    |
|-------------------------------------|-------------------------------------------------------------------------------|
| Architectural Style                 | Organisation structurelle globale d’un système                                |
| Architectural Pattern               | Solution réutilisable à un problème architectural récurrent                   |
| Architectural Tactic                | Décision de conception visant un attribut de qualité précis                   |
| Architectural Principle             | Principe guidant les décisions architecturales                                |
| Granularity                         | Niveau de finesse du découpage                                                |
| Decomposition                       | Découpage d’un système en composants                                          |
| Domain                              | Champ d’activité métier                                                       |
| Subdomain                           | Sous-ensemble d’un domaine métier                                             |
| Functional Scope                    | Ensemble des fonctionnalités couvertes                                        |
| Business Capability                 | Capacité métier d’une organisation                                            |
| Bounded Context                     | Frontière de validité d’un modèle métier                                      |
| Layer                               | Couche logique de responsabilités                                             |
| Tier                                | Niveau physique de déploiement                                                |
| Module                              | Unité logique de regroupement du code                                         |
| Component                           | Élément logiciel portant une responsabilité identifiable                      |
| Service Autonomy                    | Capacité d’un service à évoluer et fonctionner avec un minimum de dépendances |
| Data Ownership                      | Responsabilité d’un service sur ses données                                   |
| Stateless                           | Absence de conservation d’un état conversationnel entre les requêtes          |
| Stateful                            | Conservation d’un état entre les interactions                                 |
| Interoperability                    | Capacité de différents systèmes à interagir                                   |
| Cross-Cutting Concern               | Préoccupation transversale à plusieurs composants                             |
| Architectural Decision Record (ADR) | Document retraçant une décision architecturale                                |
| Trade-off                           | Compromis entre plusieurs exigences ou solutions                              |
| Adapter                             | Composant adaptant un contrat à un autre                                      |
| Connector                           | Composant encapsulant une connexion externe                                   |
| Gateway                             | Point d’accès abstrait à un système ou une ressource                          |

## 3. Software Design Terminology

| Terme                        | Définition                                                        |
|------------------------------|-------------------------------------------------------------------|
| Abstraction                  | Masquage des détails d’implémentation derrière un contrat         |
| Encapsulation                | Protection de l’état et des détails internes                      |
| Inheritance                  | Héritage de caractéristiques d’un type parent                     |
| Polymorphism                 | Utilisation de plusieurs implémentations derrière un même contrat |
| Composition                  | Construction d’un objet à partir d’autres objets                  |
| Aggregation                  | Association entre objets pouvant exister indépendamment           |
| Cohesion                     | Degré de cohérence des responsabilités d’un composant             |
| Coupling                     | Degré de dépendance entre composants                              |
| High Cohesion                | Regroupement de responsabilités fortement liées                   |
| Loose Coupling               | Faible dépendance entre composants                                |
| Separation of Concerns (SoC) | Séparation des préoccupations                                     |
| Dependency Injection (DI)    | Fourniture externe des dépendances d’un composant                 |
| Dependency Inversion         | Dépendance envers des abstractions plutôt que des détails         |
| Inversion of Control (IoC)   | Délégation du contrôle d’exécution à un mécanisme externe         |
| Contract                     | Ensemble des engagements d’une interface ou d’un composant        |
| Side Effect                  | Effet observable autre que le résultat retourné par une fonction  |
| Immutability                 | Impossibilité de modifier un objet après sa création              |
| Mutability                   | Possibilité de modifier un objet existant                         |
| Reusability                  | Capacité à réutiliser un composant                                |
| Extensibility                | Capacité à ajouter de nouveaux comportements                      |
| GoF                          | Gang of Four, auteurs du catalogue des 23 Design Patterns         |
| Framework-Provided Pattern   | Pattern dont l’implémentation est fournie par un framework        |
| Self-Implemented Pattern     | Pattern explicitement implémenté dans le code applicatif          |
| SOLID                        | Cinq principes de conception orientée objet                       |
| DRY                          | Don’t Repeat Yourself                                             |
| KISS                         | Keep It Simple, Stupid                                            |
| YAGNI                        | You Aren’t Gonna Need It                                          |
| CQS                          | Command Query Separation                                          |

## 4. Distributed Systems Terminology

### 4.1. Communication & Coordination

| Terme                           | Définition                                                                           |
|---------------------------------|--------------------------------------------------------------------------------------|
| Orchestration                   | Coordination centralisée des traitements                                             |
| Choreography                    | Coordination décentralisée des traitements                                           |
| Request/Response                | Communication basée sur une requête et une réponse                                   |
| Publish/Subscribe               | Publication de messages vers des abonnés                                             |
| Point-to-Point                  | Communication destinée à un consommateur logique                                     |
| Event-Driven Architecture (EDA) | Architecture basée sur la production et la consommation d’événements                 |
| Message Broker                  | Infrastructure intermédiaire de messagerie                                           |
| Event                           | Représentation d’un fait qui s’est produit                                           |
| Command                         | Demande d’exécution d’une action                                                     |
| Query                           | Demande de consultation                                                              |
| Message                         | Unité de données échangée entre systèmes                                             |
| Payload                         | Contenu utile d’un message                                                           |
| Topic                           | Canal logique de publication                                                         |
| Partition                       | Division d’un topic permettant notamment le parallélisme                             |
| Offset                          | Position d’un message dans une partition Kafka                                       |
| Consumer Group                  | Groupe de consommateurs partageant la consommation des partitions                    |
| Event Stream                    | Flux ordonné d’événements dans un périmètre donné                                    |
| Eventual Consistency            | Convergence progressive des états distribués en l’absence de nouvelles modifications |
| Workflow                        | Enchaînement coordonné de tâches                                                     |
| Workflow Engine                 | Moteur d’exécution et de supervision des workflows                                   |
| API Gateway                     | Point d’entrée assurant notamment le routage des API                                 |
| BFF                             | Backend for Frontend, backend adapté à un client spécifique                          |
| Service Discovery               | Découverte des instances de services disponibles                                     |
| Service Registry                | Registre des services et de leurs instances                                          |

### 4.2. Transaction & Messaging Reliability

| Terme                    | Définition                                                              |
|--------------------------|-------------------------------------------------------------------------|
| Local Transaction        | Transaction sur une ressource transactionnelle locale                   |
| Distributed Transaction  | Transaction impliquant plusieurs ressources ou systèmes                 |
| Saga                     | Coordination de transactions locales avec compensations                 |
| Compensating Transaction | Transaction compensant les effets d’une opération précédente            |
| Two-Phase Commit (2PC)   | Protocole de validation distribuée en deux phases                       |
| Try-Confirm-Cancel (TCC) | Mécanisme de réservation, confirmation ou annulation                    |
| Dual Write               | Écriture dans deux systèmes indépendants                                |
| Transactional Outbox     | Persistance atomique des données métier et des événements à publier     |
| Transactional Inbox      | Persistance des messages reçus pour fiabiliser leur traitement          |
| Outbox Publisher         | Composant chargé de publier les événements de l’Outbox                  |
| Polling Publisher        | Publication par interrogation périodique de l’Outbox                    |
| CDC                      | Change Data Capture, capture des changements en base                    |
| Idempotency              | Propriété évitant les effets supplémentaires lors d’exécutions répétées |
| Idempotency Key          | Identifiant permettant de reconnaître une opération répétée             |
| Deduplication            | Détection et élimination des doublons                                   |
| At Most Once             | Livraison au maximum une fois, avec perte possible                      |
| At Least Once            | Livraison au moins une fois, avec doublons possibles                    |
| Exactly Once             | Garantie de traitement unique dans un périmètre défini                  |
| Acknowledgment (ACK)     | Confirmation de réception ou de traitement                              |
| Dead Letter Queue (DLQ)  | Destination des messages qui n’ont pas pu être traités                  |
| Poison Message           | Message provoquant des échecs répétés                                   |

### 4.3. Event Sourcing & CQRS

| Terme                 | Définition                                                                                        |
|-----------------------|---------------------------------------------------------------------------------------------------|
| Event Sourcing        | Persistance des changements métier sous forme d’événements constituant la source de vérité        |
| Event Store           | Stockage des événements métier                                                                    |
| CQRS                  | Command Query Responsibility Segregation, séparation des responsabilités de lecture et d’écriture |
| Command Model         | Modèle destiné aux opérations de modification                                                     |
| Read Model            | Modèle destiné aux consultations                                                                  |
| Projection            | Construction d’une représentation à partir des événements                                         |
| Projector             | Composant chargé d’actualiser les projections                                                     |
| Event Replay          | Réapplication des événements historiques                                                          |
| Aggregate             | Ensemble cohérent d’objets métier formant une frontière de cohérence                              |
| Aggregate Root        | Point d’entrée principal d’un agrégat                                                             |
| Aggregate Rehydration | Reconstruction de l’état d’un agrégat depuis ses événements                                       |
| Snapshot              | Sauvegarde d’un état intermédiaire à un instant donné                                             |
| Append-Only           | Persistance par ajout sans modification des enregistrements historiques                           |
| Event Versioning      | Gestion des versions des événements                                                               |
| Temporal Query        | Consultation d’un état métier historique                                                          |
| Source of Truth       | Source de référence faisant autorité sur une donnée                                               |
| Materialized View     | Représentation précalculée et persistée des données                                               |

## 5. Resilience Terminology

| Terme                          | Définition                                                        |
|--------------------------------|-------------------------------------------------------------------|
| Resilience                     | Capacité à supporter les défaillances et à s’en remettre          |
| Fault Tolerance                | Capacité à continuer de fonctionner malgré certaines défaillances |
| Fault Isolation                | Limitation de la propagation des défaillances                     |
| Retry                          | Nouvelle tentative après un échec                                 |
| Backoff                        | Stratégie de délai entre les tentatives                           |
| Fixed Backoff                  | Délai constant                                                    |
| Linear Backoff                 | Augmentation linéaire du délai                                    |
| Exponential Backoff            | Augmentation exponentielle du délai                               |
| Jitter                         | Variation aléatoire des délais                                    |
| Circuit Breaker                | Interruption temporaire des appels vers un système défaillant     |
| Bulkhead                       | Isolation des ressources et des traitements                       |
| Timeout                        | Durée maximale autorisée pour une opération                       |
| Fallback                       | Traitement alternatif en cas d’échec                              |
| Rate Limiting                  | Limitation du nombre d’opérations par unité de temps              |
| Throttling                     | Régulation du débit des traitements                               |
| Failover                       | Basculement vers une ressource de secours                         |
| Redundancy                     | Multiplication des ressources pour limiter les interruptions      |
| Graceful Degradation           | Maintien des fonctions essentielles en mode dégradé               |
| Load Shedding                  | Rejet de certaines requêtes pour protéger le système              |
| Cascading Failure              | Propagation d’une défaillance entre composants                    |
| Single Point of Failure (SPOF) | Élément dont la panne peut rendre un système indisponible         |
| Health Check                   | Vérification de l’état d’un composant                             |

## 6. Programming & Execution Terminology

### Classification des modèles et modes d’exécution

| Dimension                   | Type          | Définition                                                                |
|-----------------------------|---------------|---------------------------------------------------------------------------|
| Organisation de l’exécution | Séquentiel    | Exécution successive des tâches.                                          |
|                             | Concurrent    | Plusieurs tâches progressent de manière entrelacée ou simultanée.         |
|                             | Parallèle     | Plusieurs tâches s’exécutent simultanément.                               |
| Attente                     | Bloquant      | Le thread appelant attend la fin de l’opération.                          |
|                             | Non bloquant  | Le thread appelant poursuit sans attendre.                                |
| Communication               | Synchrone     | L’appelant attend le résultat dans le déroulement de l’appel.             |
|                             | Asynchrone    | Le résultat est traité ultérieurement, indépendamment de l’appel initial. |
| Coordination                | Orchestration | Un composant central pilote l’enchaînement des tâches.                    |
|                             | Chorégraphie  | Les composants coordonnent leurs interactions sans orchestrateur central. |

| Terme                   | Définition                                                             |
|-------------------------|------------------------------------------------------------------------|
| Imperative Programming  | Décrire les étapes nécessaires à l’exécution                           |
| Declarative Programming | Décrire le résultat attendu plutôt que les étapes                      |
| Functional Programming  | Programmation basée sur l’évaluation et la composition de fonctions    |
| OOP                     | Object-Oriented Programming                                            |
| AOP                     | Aspect-Oriented Programming                                            |
| Reactive Programming    | Programmation fondée sur les flux et la propagation des changements    |
| Concurrency             | Progression de plusieurs tâches sur une même période                   |
| Parallelism             | Exécution simultanée de plusieurs tâches                               |
| Multithreading          | Utilisation de plusieurs threads                                       |
| Thread Safety           | Comportement correct en présence d’accès concurrents                   |
| Race Condition          | Résultat dépendant de l’ordre imprévisible des exécutions              |
| Deadlock                | Blocage mutuel de plusieurs traitements                                |
| Livelock                | Traitements actifs mais incapables de progresser                       |
| Starvation              | Privation prolongée d’accès aux ressources                             |
| Atomic Operation        | Opération indivisible dans un contexte donné                           |
| CPU-Bound               | Traitement principalement limité par le processeur                     |
| I/O-Bound               | Traitement principalement limité par les entrées-sorties               |
| Thread Pool             | Ensemble de threads réutilisables                                      |
| Platform Thread         | Thread Java généralement associé à un thread du système d’exploitation |
| Virtual Thread          | Thread léger géré par la JVM                                           |
| Buffer                  | Zone de stockage intermédiaire                                         |
| Backpressure            | Régulation d’un producteur selon la capacité du consommateur           |
| Stream                  | Flux de données ou abstraction de traitement d’éléments                |
| Pipeline                | Enchaînement d’étapes de traitement                                    |
| Serialization           | Conversion d’un objet en représentation transmissible ou stockable     |
| Deserialization         | Reconstruction d’un objet depuis une représentation                    |
| Marshalling             | Préparation et transformation de données pour leur transmission        |
| Unmarshalling           | Reconstruction des données transmises                                  |
| Type Inference          | Déduction automatique d’un type                                        |
| Lambda Expression       | Expression représentant un comportement fonctionnel                    |
| Functional Interface    | Interface Java possédant une seule méthode abstraite fonctionnelle     |
| Garbage Collection      | Libération automatique de la mémoire des objets devenus inaccessibles  |

## 7. Database Engineering Terminology

| Terme               | Définition                                                    |
|---------------------|---------------------------------------------------------------|
| CRUD                | Create, Read, Update, Delete                                  |
| ACID                | Atomicity, Consistency, Isolation, Durability                 |
| Atomicity           | Exécution intégrale ou annulation d’une transaction           |
| Consistency         | Respect des contraintes de cohérence                          |
| Isolation           | Maîtrise des interactions entre transactions concurrentes     |
| Durability          | Conservation des données après validation                     |
| Commit              | Validation d’une transaction                                  |
| Rollback            | Annulation d’une transaction                                  |
| Locking             | Verrouillage des ressources                                   |
| Optimistic Locking  | Détection des modifications concurrentes, souvent par version |
| Pessimistic Locking | Verrouillage préventif des ressources                         |
| Dirty Read          | Lecture de données non validées                               |
| Non-Repeatable Read | Lecture différente d’une même donnée dans une transaction     |
| Phantom Read        | Apparition ou disparition de résultats entre deux lectures    |
| Indexing            | Création de structures accélérant les recherches              |
| Normalization       | Organisation visant à réduire les redondances                 |
| Denormalization     | Introduction volontaire de redondances                        |
| Replication         | Copie des données entre plusieurs ressources                  |
| Partitioning        | Division logique ou physique des données                      |
| Sharding            | Répartition horizontale des données entre plusieurs instances |
| Connection Pooling  | Réutilisation des connexions                                  |
| Caching             | Conservation de données pour accélérer leur accès             |
| Cache Hit           | Donnée trouvée dans le cache                                  |
| Cache Miss          | Donnée absente du cache                                       |
| Cache Invalidation  | Invalidation de données mises en cache                        |
| TTL                 | Time To Live, durée de validité d’une donnée                  |
| OLTP                | Online Transaction Processing                                 |
| OLAP                | Online Analytical Processing                                  |
| ORM                 | Object-Relational Mapping                                     |
| DAO                 | Data Access Object                                            |
| Migration           | Évolution de la structure ou déplacement des données          |

## 8. Software Quality Terminology

| Terme                  | Définition                                                             |
|------------------------|------------------------------------------------------------------------|
| Clean Code             | Code lisible, compréhensible et maintenable                            |
| Best Practice          | Pratique éprouvée dans un contexte donné                               |
| Coding Standard        | Règles encadrant l’écriture du code                                    |
| Coding Convention      | Convention d’organisation et de style du code                          |
| Code Review            | Examen du code par d’autres développeurs                               |
| Refactoring            | Amélioration structurelle sans modification du comportement observable |
| Extract Method         | Extraction d’une portion de code dans une méthode                      |
| Extract Class          | Extraction d’une responsabilité dans une classe                        |
| Technical Debt         | Coût futur associé aux compromis techniques                            |
| Code Smell             | Symptôme potentiel d’un problème de conception                         |
| Anti-Pattern           | Solution récurrente produisant généralement des conséquences négatives |
| Overengineering        | Introduction de complexité disproportionnée                            |
| Gold Plating           | Ajout de fonctionnalités non demandées                                 |
| Boilerplate            | Code répétitif nécessaire à une implémentation                         |
| Dead Code              | Code inaccessible ou sans utilisation                                  |
| Static Analysis        | Analyse du code sans l’exécuter                                        |
| Dynamic Analysis       | Analyse du logiciel pendant son exécution                              |
| Quality Gate           | Ensemble de critères conditionnant la validation d’un livrable         |
| Quality Metric         | Indicateur mesurable de qualité                                        |
| Code Coverage          | Proportion du code exécutée pendant les tests                          |
| Cyclomatic Complexity  | Nombre de chemins d’exécution linéairement indépendants                |
| Cognitive Complexity   | Difficulté de compréhension de la logique du code                      |
| Code Duplication       | Répétition de portions de code                                         |
| Quality Assurance (QA) | Activités visant à assurer la qualité des processus et produits        |
| Quality Control (QC)   | Vérification de la conformité des livrables                            |
| Regression             | Dégradation d’un comportement précédemment fonctionnel                 |
| Defect Density         | Nombre de défauts rapporté à une unité de taille du logiciel           |

## 9. Quality Attributes & Performance

| Terme              | Définition                                                    |
|--------------------|---------------------------------------------------------------|
| Maintainability    | Facilité de maintenance                                       |
| Reliability        | Capacité à fonctionner correctement dans le temps             |
| Availability       | Capacité à rester disponible                                  |
| Scalability        | Capacité à supporter une augmentation de charge               |
| Elasticity         | Adaptation dynamique des ressources à la charge               |
| Performance        | Efficacité du traitement                                      |
| Latency            | Délai associé à une opération ou une communication            |
| Response Time      | Temps total nécessaire pour obtenir une réponse               |
| Throughput         | Quantité d’opérations traitées par unité de temps             |
| Bottleneck         | Élément limitant la performance globale                       |
| Testability        | Facilité de test                                              |
| Portability        | Facilité de transfert vers un autre environnement             |
| Modularity         | Organisation en composants distincts                          |
| Usability          | Facilité d’utilisation                                        |
| Security           | Protection des ressources et des données                      |
| Horizontal Scaling | Ajout d’instances                                             |
| Vertical Scaling   | Augmentation des ressources d’une instance                    |
| Load Balancing     | Répartition de la charge entre plusieurs instances            |
| Profiling          | Analyse de la consommation des ressources pendant l’exécution |
| Memory Leak        | Rétention involontaire de mémoire devenue inutile             |

## 10. Software Testing Terminology

| Terme               | Définition                                                                 |
|---------------------|----------------------------------------------------------------------------|
| Unit Testing        | Test d’une unité de code                                                   |
| Integration Testing | Vérification des interactions entre composants                             |
| End-to-End Testing  | Vérification d’un parcours complet                                         |
| Regression Testing  | Vérification des fonctionnalités existantes après modification             |
| Contract Testing    | Vérification des contrats entre systèmes                                   |
| Smoke Testing       | Vérification rapide des fonctionnalités essentielles                       |
| Performance Testing | Évaluation des performances                                                |
| Load Testing        | Évaluation sous une charge attendue                                        |
| Stress Testing      | Évaluation au-delà des conditions normales                                 |
| Acceptance Testing  | Vérification de la conformité aux critères d’acceptation                   |
| Test Double         | Objet remplaçant une dépendance pendant les tests                          |
| Mock                | Objet simulant un collaborateur et permettant de vérifier les interactions |
| Stub                | Objet fournissant des réponses prédéfinies                                 |
| Spy                 | Objet permettant d’observer les appels, souvent avec un comportement réel  |
| Fake                | Implémentation simplifiée mais fonctionnelle                               |
| Test Fixture        | État et données nécessaires à l’exécution d’un test                        |
| Assertion           | Vérification d’un résultat attendu                                         |
| TDD                 | Test-Driven Development                                                    |
| BDD                 | Behavior-Driven Development                                                |
| ATDD                | Acceptance Test-Driven Development                                         |
| AAA                 | Arrange, Act, Assert                                                       |
| Given-When-Then     | Structure de description d’un scénario comportemental                      |
| Test Pyramid        | Modèle de répartition des différents niveaux de tests                      |
| Line Coverage       | Pourcentage de lignes exécutées pendant les tests                          |
| Branch Coverage     | Pourcentage de branches conditionnelles exécutées                          |
| Method Coverage     | Pourcentage de méthodes exécutées                                          |

## 11. Observability Terminology

| Terme           | Définition                                                            |
|-----------------|-----------------------------------------------------------------------|
| Logging         | Enregistrement des événements d’exécution                             |
| Tracing         | Suivi du cheminement d’une opération                                  |
| Metrics         | Mesures quantitatives du système                                      |
| Monitoring      | Surveillance de l’état d’un système                                   |
| Observability   | Capacité à comprendre l’état interne à partir des signaux disponibles |
| Trace           | Ensemble des opérations liées à une requête ou un traitement          |
| Span            | Unité de travail dans une trace                                       |
| Trace ID        | Identifiant d’une trace                                               |
| Span ID         | Identifiant d’une opération dans une trace                            |
| Correlation ID  | Identifiant permettant de relier plusieurs événements ou opérations   |
| Request ID      | Identifiant d’une requête                                             |
| MDC             | Mapped Diagnostic Context, contexte associé aux logs                  |
| Telemetry       | Données collectées sur le fonctionnement d’un système                 |
| Instrumentation | Ajout de mécanismes de collecte de télémétrie                         |
| Audit Trail     | Historique traçable des actions réalisées                             |
| Alerting        | Déclenchement d’alertes selon des conditions                          |
| SLI             | Service Level Indicator                                               |
| SLO             | Service Level Objective                                               |
| SLA             | Service Level Agreement                                               |
| MTTR            | Mean Time To Repair ou Recover selon le contexte                      |
| MTBF            | Mean Time Between Failures                                            |
| Sampling        | Sélection d’une partie des données de télémétrie à conserver          |

## 12. Software Security Terminology

| Terme              | Définition                                                                   |
|--------------------|------------------------------------------------------------------------------|
| Authentication     | Vérification de l’identité                                                   |
| Authorization      | Vérification des permissions                                                 |
| Credential         | Élément permettant de prouver une identité                                   |
| Access Token       | Jeton permettant d’accéder à une ressource protégée                          |
| Refresh Token      | Jeton permettant d’obtenir un nouvel Access Token                            |
| ID Token           | Jeton contenant des informations sur l’authentification de l’utilisateur     |
| JWT                | JSON Web Token                                                               |
| OAuth2             | Framework d’autorisation                                                     |
| OIDC               | OpenID Connect, protocole d’identité basé sur OAuth2                         |
| SSO                | Single Sign-On                                                               |
| IAM                | Identity and Access Management                                               |
| RBAC               | Role-Based Access Control                                                    |
| ABAC               | Attribute-Based Access Control                                               |
| Zero Trust         | Approche ne supposant aucune confiance implicite                             |
| Least Privilege    | Attribution des permissions strictement nécessaires                          |
| Segregation        | Séparation des accès, ressources ou responsabilités                          |
| Encryption         | Transformation réversible de données à l’aide d’une clé                      |
| Hashing            | Transformation produisant une empreinte                                      |
| Salt               | Valeur ajoutée pour diversifier les empreintes                               |
| TLS                | Protocole de sécurisation des communications                                 |
| mTLS               | Authentification mutuelle via TLS                                            |
| CORS               | Mécanisme contrôlant les accès HTTP inter-origines par le navigateur         |
| CSRF               | Exploitation de requêtes effectuées au nom d’un utilisateur authentifié      |
| XSS                | Injection de scripts dans un contexte web                                    |
| SQL Injection      | Injection de commandes SQL                                                   |
| Secret Management  | Gestion sécurisée des secrets                                                |
| Vulnerability      | Faiblesse exploitable d’un système                                           |
| Client Credentials | Flux OAuth2 permettant à un client d’obtenir un jeton pour son propre compte |
| API Key            | Clé identifiant ou authentifiant un consommateur d’API                       |

## 13. DevOps & Software Delivery Terminology

| Terme                        | Définition                                              |
|------------------------------|---------------------------------------------------------|
| CI                           | Continuous Integration                                  |
| Continuous Delivery          | Maintien du logiciel dans un état déployable            |
| Continuous Deployment        | Déploiement automatique des changements validés         |
| Build                        | Transformation du code source en artefacts exploitables |
| Artifact                     | Livrable produit par le processus de construction       |
| Pipeline                     | Enchaînement automatisé d’étapes                        |
| Container                    | Environnement d’exécution isolé                         |
| Image                        | Modèle utilisé pour créer un conteneur                  |
| Container Orchestration      | Gestion automatisée des conteneurs                      |
| Rolling Update               | Mise à jour progressive des instances                   |
| Blue-Green Deployment        | Basculement entre deux environnements                   |
| Canary Deployment            | Déploiement auprès d’une fraction des utilisateurs      |
| Feature Flag                 | Activation conditionnelle d’une fonctionnalité          |
| Infrastructure as Code (IaC) | Gestion de l’infrastructure sous forme de code          |
| Configuration Management     | Gestion des configurations et versions                  |
| Provisioning                 | Mise à disposition des ressources                       |
| Rollback Deployment          | Retour à une version précédente                         |
| GitOps                       | Gestion déclarative des déploiements à partir de Git    |
| Versioning                   | Gestion des différentes versions d’un logiciel          |
| Semantic Versioning          | Versionnement selon le format Major.Minor.Patch         |
| Release                      | Version du logiciel mise à disposition                  |
| Deployment                   | Installation d’une version dans un environnement        |

## 14. Software Engineering Management

| Terme                      | Définition                                                       |
|----------------------------|------------------------------------------------------------------|
| SDLC                       | Software Development Life Cycle                                  |
| Requirement                | Exigence fonctionnelle ou non fonctionnelle                      |
| Functional Requirement     | Comportement attendu du logiciel                                 |
| Non-Functional Requirement | Exigence de qualité ou contrainte du système                     |
| User Story                 | Expression d’un besoin utilisateur                               |
| Use Case                   | Description d’une interaction répondant à un objectif            |
| Acceptance Criteria        | Conditions de validation d’une fonctionnalité                    |
| Definition of Done         | Critères communs d’achèvement d’un travail                       |
| Definition of Ready        | Critères de préparation d’un travail                             |
| POC                        | Proof of Concept, validation de faisabilité                      |
| MVP                        | Minimum Viable Product                                           |
| Prototype                  | Représentation expérimentale d’une solution                      |
| Spike                      | Investigation limitée dans le temps pour réduire une incertitude |
| Benchmark                  | Évaluation comparative selon des critères définis                |
| Impact Analysis            | Analyse des conséquences d’une modification                      |
| Root Cause Analysis (RCA)  | Recherche de la cause profonde d’un problème                     |
| Postmortem                 | Analyse rétrospective d’un incident                              |
| Roadmap                    | Plan d’évolution d’un produit ou système                         |
| Governance                 | Cadre de décision et de contrôle                                 |
| Technical Leadership       | Orientation et accompagnement technique d’une équipe             |
| Architectural Guideline    | Directive guidant la conception architecturale                   |
| Estimation                 | Évaluation de l’effort nécessaire à une réalisation              |
| Backlog                    | Ensemble des travaux identifiés et restant à traiter             |
| Prioritization             | Classement des travaux selon leur importance                     |
| Risk Assessment            | Identification et évaluation des risques                         |
| Technical Feasibility      | Évaluation de la faisabilité technique                           |

## Table of Contents

``` text
Glossary.md
│
├── 01. Function & Method Classification
│   ├── By Role
│   ├── By Distributed System Role
│   ├── By Behavior
│   ├── By Execution Model
│   ├── By Functional Signature
│   ├── By Declaration
│   ├── By Object-Oriented Mechanism
│   ├── By Visibility
│   └── By Reusability
│
├── 02. Software Architecture
├── 03. Software Design
├── 04. Distributed Systems
│   ├── Communication & Coordination
│   ├── Transaction & Messaging Reliability
│   └── Event Sourcing & CQRS
│
├── 05. Resilience
├── 06. Programming & Execution
├── 07. Database Engineering
├── 08. Software Quality
├── 09. Quality Attributes & Performance
├── 10. Software Testing
├── 11. Observability
├── 12. Software Security
├── 13. DevOps & Software Delivery
└── 14. Software Engineering Management
```

## Knowledge Base Structure

``` text
Software Engineering/
├── README.md
├── Glossary.md
├── Software Architecture/
├── Software Design/
├── Software Quality/
├── Software Testing/
├── Software Development/
├── Backend Engineering/
├── Frontend Engineering/
├── Database Engineering/
├── Software Security/
├── DevOps Engineering/
├── Observability/
└── Software Engineering Management/
```

Convention : le glossaire contient les appellations, classifications et
définitions courtes. Les dossiers thématiques contiennent les
explications approfondies, les implémentations, les cas d’utilisation et
les bonnes pratiques.

Cette classification est pédagogique et non normative. Les catégories
peuvent se chevaucher, et certaines appellations désignent des rôles de
composants plutôt que des types formels de méthodes Java.
