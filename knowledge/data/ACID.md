# ACID – Propriétés des transactions en base de données

## 1. Définition

ACID est un ensemble de quatre propriétés garantissant la fiabilité et l'intégrité des transactions dans les systèmes de gestion de bases de données relationnelles (SGBDR).

Objectif : garantir qu'une transaction conserve la cohérence des données, même en cas d'erreur, de concurrence ou de panne système.

ACID signifie :

- **Atomicity** : Atomicité
- **Consistency** : Cohérence
- **Isolation** : Isolation
- **Durability** : Durabilité

## 2. Les quatre propriétés ACID

### 2.1 Atomicity – Atomicité

Une transaction est une unité indivisible : toutes ses opérations sont validées ou aucune ne l'est.

Principe : **All or Nothing**.

Exemple : transfert bancaire de 1 000 DH.

1. Débiter le compte source.
2. Créditer le compte destination.

Si le crédit échoue, le débit doit être annulé.

Mécanismes :
- COMMIT : validation de la transaction.
- ROLLBACK : annulation de la transaction.
- Gestion transactionnelle par le SGBD.

### 2.2 Consistency – Cohérence

Une transaction doit faire passer la base de données d'un état valide vers un autre état valide.

Les contraintes d'intégrité doivent être respectées avant et après chaque transaction.

Exemples :
- PRIMARY KEY.
- FOREIGN KEY.
- UNIQUE.
- NOT NULL.
- CHECK.
- Contraintes métier.

```sql
CREATE TABLE compte (
    id NUMBER PRIMARY KEY,
    solde NUMBER CHECK (solde >= 0)
);
```

Une opération qui viole une contrainte doit être rejetée.

**Responsabilité :** le SGBD garantit les contraintes déclarées ; l'application doit également garantir les règles métier.

### 2.3 Isolation – Isolation

Les transactions concurrentes doivent s'exécuter sans produire d'incohérences dues aux interférences entre elles.

Objectif : contrôler la visibilité des modifications et les conflits entre transactions.

Principaux phénomènes de concurrence :

| Phénomène | Description |
|---|---|
| Dirty Read | Lecture d'une donnée non validée par une autre transaction. |
| Non-Repeatable Read | Une même lecture retourne des valeurs différentes au sein d'une transaction. |
| Phantom Read | Une nouvelle lecture retourne des lignes supplémentaires ou manquantes. |
| Lost Update | Une modification écrase celle d'une autre transaction. |

Niveaux d'isolation SQL :

| Niveau | Comportement |
|---|---|
| READ UNCOMMITTED | Autorise les lectures non validées. |
| READ COMMITTED | Empêche les Dirty Reads. |
| REPEATABLE READ | Garantit une stabilité des lectures selon le SGBD. |
| SERIALIZABLE | Garantit un comportement équivalent à une exécution séquentielle. |

Mécanismes possibles :
- Verrous pessimistes : SELECT FOR UPDATE.
- Verrous optimistes : @Version avec JPA.
- MVCC : Multi-Version Concurrency Control.
- Niveaux d'isolation transactionnelle.

### 2.4 Durability – Durabilité

Une transaction validée doit survivre aux pannes du processus ou du serveur, selon les garanties du SGBD et sa configuration.

Après un COMMIT :
- Les modifications sont considérées comme validées.
- Les données doivent être récupérables après un redémarrage.
- Le SGBD utilise des mécanismes de journalisation et de récupération.

Exemples :
- Oracle : Redo Logs.
- PostgreSQL : Write-Ahead Logging (WAL).
- MySQL InnoDB : Redo Log.

## 3. Gestion transactionnelle avec Spring Boot

Spring fournit une abstraction de gestion transactionnelle via `PlatformTransactionManager`.

Annotation principale : `@Transactional`.

```java
@Service
@RequiredArgsConstructor
public class VirementService {

    private final CompteRepository compteRepository;

    @Transactional
    public void effectuerVirement(
            Long sourceId,
            Long destinationId,
            BigDecimal montant) {

        Compte source = compteRepository.findById(sourceId)
                .orElseThrow();

        Compte destination = compteRepository.findById(destinationId)
                .orElseThrow();

        source.debiter(montant);
        destination.crediter(montant);
    }
}
```

Comportement par défaut de Spring :
- Démarre une transaction si nécessaire.
- Valide la transaction si la méthode se termine normalement.
- Effectue un rollback par défaut sur les exceptions non contrôlées (`RuntimeException` et `Error`).
- Ne déclenche pas automatiquement un rollback sur toutes les exceptions checked.

Configuration possible :

```java
@Transactional(
    propagation = Propagation.REQUIRED,
    isolation = Isolation.READ_COMMITTED,
    rollbackFor = Exception.class,
    timeout = 30
)
public void traiterOperation() {
    // Traitement transactionnel
}
```

### Attributs importants de @Transactional

| Attribut | Rôle |
|---|---|
| propagation | Définit le comportement vis-à-vis d'une transaction existante. |
| isolation | Définit le niveau d'isolation. |
| readOnly | Indique une transaction destinée principalement à la lecture. |
| timeout | Définit la durée maximale autorisée. |
| rollbackFor | Définit les exceptions déclenchant un rollback. |
| noRollbackFor | Définit les exceptions ne déclenchant pas de rollback. |

## 4. Points de vigilance Tech Lead

### 4.1 Frontières transactionnelles

Une transaction doit avoir une frontière cohérente avec une opération métier.

Éviter :
- Les transactions trop longues.
- Les appels HTTP externes dans une transaction DB.
- Les traitements lourds dans une transaction unique.
- Les transactions couvrant inutilement plusieurs couches.

### 4.2 Transactions entre plusieurs bases de données

`@Transactional` ne garantit pas automatiquement une transaction atomique entre plusieurs bases de données.

Exemple :
- Oracle : mise à jour du dossier.
- PostgreSQL : enregistrement d'un historique.

Si chaque base possède son propre TransactionManager, les deux opérations ne sont pas automatiquement atomiques.

Solutions possibles :
- JTA / transactions distribuées XA.
- Saga Pattern.
- Outbox Pattern.
- Compensation métier.

### 4.3 Propagation des transactions

Principales stratégies :

| Propagation | Comportement |
|---|---|
| REQUIRED | Rejoint la transaction existante ou en crée une. |
| REQUIRES_NEW | Suspend la transaction existante et en crée une nouvelle. |
| SUPPORTS | Rejoint une transaction si elle existe. |
| MANDATORY | Exige une transaction existante. |
| NOT_SUPPORTED | Exécute sans transaction, en suspendant celle existante. |
| NEVER | Refuse toute transaction existante. |
| NESTED | Utilise une transaction imbriquée si le gestionnaire la supporte. |

Attention : REQUIRES_NEW crée une transaction indépendante, mais ne constitue pas une solution de transaction distribuée.

## 5. ACID dans une architecture microservices

ACID est naturellement adapté aux transactions locales d'une base de données.

Dans une architecture microservices, une opération métier peut traverser plusieurs services et plusieurs bases de données.

Exemple :

Commande → Paiement → Stock → Livraison.

Une transaction ACID classique ne couvre pas automatiquement l'ensemble de cette chaîne.

Approches utilisées :

- **Saga Pattern** : orchestration ou chorégraphie de transactions locales avec opérations de compensation.
- **Outbox Pattern** : publication fiable d'événements après une transaction locale.
- **Eventual Consistency** : convergence des données vers un état cohérent.
- **Idempotency** : permet de rejouer une opération sans produire plusieurs fois le même effet métier.

## 6. ACID vs BASE

| ACID | BASE |
|---|---|
| Atomicity | Basically Available |
| Consistency | Soft State |
| Isolation | Eventual Consistency |
| Durability | — |
| Cohérence transactionnelle forte | Cohérence éventuelle selon le système |

BASE signifie :
- Basically Available.
- Soft State.
- Eventual Consistency.

ACID et BASE répondent à des problématiques différentes. Le choix dépend des exigences métier et de l'architecture.

## 7. Bonnes pratiques à retenir

- Définir les frontières transactionnelles au niveau des services métier.
- Privilégier des transactions courtes.
- Choisir le niveau d'isolation selon les besoins métier.
- Utiliser les contraintes SQL pour protéger l'intégrité des données.
- Prévenir les mises à jour concurrentes avec le verrouillage optimiste ou pessimiste.
- Comprendre les comportements de rollback.
- Ne pas supposer que plusieurs TransactionManager partagent une transaction atomique.
- Éviter les appels réseau dans une transaction DB.
- Utiliser Saga et Outbox pour les processus distribués lorsque nécessaire.
- Tester les scénarios de concurrence, de rollback et de panne.

## 8. Concepts associés à approfondir

- Transaction Management.
- Spring Transaction Management.
- PlatformTransactionManager.
- Propagation et Isolation.
- Optimistic Locking / Pessimistic Locking.
- MVCC.
- Deadlock.
- Dirty Read / Lost Update.
- Distributed Transactions.
- Two-Phase Commit (2PC).
- Saga Pattern.
- Outbox Pattern.
- Eventual Consistency.

## 9. Synthèse

ACID constitue le socle de fiabilité des transactions en base de données.

Un Tech Lead doit maîtriser non seulement les quatre propriétés, mais également leurs implications sur :
- La conception des services métier.
- La concurrence d'accès aux données.
- Les frontières transactionnelles.
- Les interactions entre plusieurs bases.
- Les architectures distribuées et microservices.