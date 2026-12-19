# Batch Processing

## 1. Définition

Le **Batch Processing** (traitement par lots) est un mode de traitement qui consiste à exécuter un ensemble de données en masse, de manière automatisée, sans intervention utilisateur pour chaque opération.

**Data Batch Processing** : traitement d'un volume important de données regroupées en lots (*batches*), généralement selon une planification ou un déclenchement spécifique.

### Caractéristiques
- Traitement de volumes importants de données.
- Exécution automatique et différée.
- Traitement par lots plutôt que requête par requête.
- Gestion des erreurs et reprise après incident.
- Transactions et gestion des points de commit.
- Possibilité de parallélisation.

## 2. Spring Batch

**Spring Batch** est un framework Spring dédié à l'implémentation de traitements batch robustes, volumineux et transactionnels.

Il fournit les mécanismes nécessaires pour :
- Organiser les traitements en Jobs et Steps.
- Lire, transformer et écrire les données.
- Gérer les transactions et les commits.
- Gérer les erreurs, les reprises et les redémarrages.
- Exécuter les traitements en parallèle.
- Suivre l'état et l'historique des exécutions.

## 3. Configuration nécessaire

- `spring-boot-starter-batch` : intégration Spring Batch.
- `@EnableBatchProcessing` : activation de l'infrastructure Batch selon le mode de configuration utilisé.
- `DataSource` : accès à la base de données.
- `PlatformTransactionManager` : gestion transactionnelle.
- **JobRepository** : stockage des métadonnées des Jobs, Steps et exécutions.
- **JobLauncher** : lancement des Jobs.

Les métadonnées Batch nécessitent des tables dédiées (`BATCH_JOB_INSTANCE`, `BATCH_JOB_EXECUTION`, `BATCH_STEP_EXECUTION`, etc.).

## 4. Architecture Spring Batch

### Job

Un **Job** représente un traitement batch complet. Il est composé d'un ou plusieurs Steps.

### Step

Un **Step** représente une unité de traitement indépendante au sein d'un Job.

Deux principaux types :
- **Tasklet** : exécution d'une tâche unique ou d'une opération personnalisée.
- **Chunk-oriented processing** : traitement des données par lots avec lecture, transformation et écriture.

### Job Runner

Le Job Runner est le mécanisme qui déclenche l'exécution d'un Job.

Principales possibilités :
- **ApplicationRunner** : lancement au démarrage de l'application Spring Boot.
- **CommandLineRunner** : lancement au démarrage avec accès aux arguments de la ligne de commande.
- **Scheduler** : déclenchement périodique ou à une date définie, généralement avec `@Scheduled`.

Le Job Runner utilise le JobLauncher pour lancer le Job.

### JobLauncher

Responsable du lancement d'un Job avec ses paramètres (*JobParameters*).

Il délègue l'exécution à l'infrastructure Spring Batch.

## 5. Chunk-oriented Processing

Le traitement par Chunk consiste à traiter les données en groupes successifs plutôt que de les charger intégralement en mémoire.

### Les composants

- **ItemReader** : lecture des données depuis une source (base de données, fichier, API...).
- **ItemProcessor** : transformation, validation ou filtrage des données.
- **ItemWriter** : écriture des données dans une destination.

### Chunk

Un Chunk représente un groupe d'éléments lus et traités avant leur écriture.

### Commit Interval

Le Commit Interval définit le nombre d'éléments traités avant le déclenchement d'un commit transactionnel.

Il détermine la taille du Chunk.

Cycle de traitement :

1. ItemReader : lecture des éléments.
2. ItemProcessor : transformation des éléments.
3. ItemWriter : écriture du Chunk.
4. Commit : validation de la transaction.
5. Répétition jusqu'à épuisement des données.

**Important :** le commit intervient après l'écriture du Chunk, et non après chaque élément lu.

## 6. Configuration et orchestration des Jobs

### JobBuilder

Permet de déclarer un Job et son enchaînement de Steps.

Principales possibilités :
- `start()` : définir le premier Step.
- `next()` : enchaîner avec un Step suivant.
- `flow()` : définir un flux d'exécution plus complexe.
- `end()` : terminer le Job.
- `build()` : construire le Job.

### StepBuilder

Permet de configurer un Step :
- Type de traitement : Tasklet ou Chunk.
- ItemReader.
- ItemProcessor.
- ItemWriter.
- Commit Interval.
- Transaction Manager.

**Remarque :** `JobBuilderFactory` et `StepBuilderFactory` sont des mécanismes historiques. Les versions récentes de Spring Batch privilégient directement `JobBuilder` et `StepBuilder` avec le `JobRepository`.

## 7. Conditions d'enchaînement des Steps

Spring Batch permet de contrôler le parcours d'un Job selon le statut d'exécution d'un Step.

Principales conditions :
- `on("COMPLETED")` : continuer si le Step réussit.
- `on("FAILED")` : suivre un chemin en cas d'échec.
- `on("*")` : correspond à tous les statuts.

Principaux mécanismes :
- `next()` : enchaînement séquentiel.
- `on()` : définition d'une condition.
- `to()` : désignation du Step suivant.
- `from()` : définition d'une branche à partir d'un Step.
- `end()` : terminaison du flux.
- `fail()` : terminer le Job en échec.
- `stopAndRestart()` : arrêter le Job et définir un point de redémarrage.

## 8. Parallélisme et exécution

Spring Batch propose plusieurs mécanismes pour accélérer les traitements :

- **Multi-threaded Step** : traitement concurrent des éléments d'un Step.
- **Parallel Steps** : exécution simultanée de plusieurs Steps indépendants.
- **Partitioning** : division des données en partitions traitées par plusieurs Steps.
- **Remote Chunking** : distribution du traitement des Chunks entre plusieurs processus.
- **Remote Partitioning** : distribution des partitions entre plusieurs processus ou machines.

### Différence entre parallélisme et partitionnement

- Parallélisme : plusieurs opérations s'exécutent simultanément.
- Partitionnement : division du volume de données en sous-ensembles indépendants pour permettre leur traitement parallèle.

## 9. Métadonnées et cycle de vie

Spring Batch conserve les informations d'exécution pour assurer le suivi et la reprise des traitements.

Principales notions :
- **JobInstance** : instance logique d'un Job identifiée par ses paramètres d'identification.
- **JobExecution** : tentative d'exécution d'une JobInstance.
- **StepExecution** : exécution d'un Step.
- **ExecutionContext** : stockage d'informations nécessaires à la reprise d'un traitement.

### Statuts principaux

- `STARTING` : démarrage.
- `STARTED` : en cours.
- `COMPLETED` : terminé avec succès.
- `FAILED` : échec.
- `STOPPED` : arrêté.
- `ABANDONED` : abandonné.
- `UNKNOWN` : état indéterminé.

## 10. Gestion des erreurs et reprise

Spring Batch propose plusieurs mécanismes :

- **Retry** : nouvelle tentative après une erreur.
- **Skip** : ignorer certains éléments en erreur.
- **Restart** : reprendre un Job interrompu à partir d'un point de reprise.
- **Rollback** : annuler les opérations de la transaction courante.
- **ExecutionContext** : conserver les informations nécessaires à la reprise.

