# Idempotent Consumer Pattern

## Définition

L'**Idempotent Consumer Pattern** garantit qu'un même événement ne produit qu'un seul effet métier, même s'il est reçu plusieurs fois par un consommateur.

Il repose sur un identifiant unique `eventId` permettant de détecter les événements déjà traités.

**Objectif :** éviter les traitements en double lors des redeliveries ou des retries de messages (Kafka, RabbitMQ).

## Principe

1. Le Consumer reçoit un événement contenant un `eventId`.
2. Il vérifie si cet identifiant existe dans la table `PROCESSED_EVENTS`.
3. S'il existe, il ignore l'événement.
4. Sinon, il exécute le traitement métier et enregistre l'identifiant.
5. Le traitement métier et l'enregistrement de l'identifiant sont effectués dans la même transaction.

## Exemple Spring Boot / JPA

### Entité

```java
@Entity
@Table(name = "PROCESSED_EVENTS")
public class ProcessedEvent {

    @Id
    private String eventId;
}
```

### Repository

```java
public interface ProcessedEventRepository
        extends JpaRepository<ProcessedEvent, String> {
}
```

### Consumer

```java
@Component
@RequiredArgsConstructor
public class OrderConsumer {

    private final ProcessedEventRepository repository;
    private final OrderService orderService;

    @Transactional
    @KafkaListener(topics = "orders")
    public void consume(OrderEvent event) {

        if (repository.existsById(event.eventId())) {
            return;
        }

        orderService.process(event);

        repository.save(new ProcessedEvent(event.eventId()));
    }
}
```

## Règle fondamentale

Le traitement métier et l'enregistrement de `eventId` doivent être atomiques dans la même transaction.

| Situation | Comportement |
|---|---|
| Premier événement reçu | Traitement métier exécuté |
| Même événement reçu à nouveau | Événement ignoré |
| Échec du traitement | Rollback, événement non marqué comme traité |
| Redelivery après succès | Doublon détecté et ignoré |

**À retenir :** `eventId` identifie l'événement, `PROCESSED_EVENTS` conserve son historique de traitement et le Consumer évite de reproduire ses effets métier.