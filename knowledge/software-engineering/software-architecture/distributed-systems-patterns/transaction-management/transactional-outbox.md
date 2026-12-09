# Transactional Outbox Pattern

## Définition

Le **Transactional Outbox** est un pattern d'architecture permettant de garantir la cohérence entre une transaction en base de données et la publication d'un événement vers un système externe (Kafka, RabbitMQ, etc.).

Il consiste à enregistrer l'événement dans une table `OUTBOX`, au sein de la même transaction que l'opération métier.

La publication effective de l'événement est ensuite réalisée par un processus indépendant.

## Principe de fonctionnement

1. Le service exécute l'opération métier.
2. Il enregistre les données métier dans la base.
3. Il enregistre l'événement correspondant dans la table `OUTBOX`.
4. Les deux écritures sont validées dans une seule transaction.
5. Un Publisher récupère les événements non publiés et les transmet au broker.
6. Après publication réussie, l'événement est marqué comme publié.

**Garantie :** si l'enregistrement métier ou l'enregistrement Outbox échoue, toute la transaction est annulée. La publication externe est indépendante de cette transaction.

## Exemple Spring Boot / JPA / Kafka

### 1. Entité Outbox

```java
@Entity
@Table(name = "OUTBOX")
@Getter
@Setter
public class OutboxEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String aggregateId;

    private String eventType;

    @Column(columnDefinition = "TEXT")
    private String payload;

    private boolean published = false;
}
```

### 2. Service métier

```java
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OutboxRepository outboxRepository;
    private final ObjectMapper objectMapper;

    @Transactional
    public void createOrder(Order order) throws JsonProcessingException {

        orderRepository.save(order);

        OutboxEvent event = new OutboxEvent();
        event.setAggregateId(order.getId().toString());
        event.setEventType("ORDER_CREATED");
        event.setPayload(objectMapper.writeValueAsString(order));

        outboxRepository.save(event);
    }
}
```

Les deux `save()` appartiennent à la même transaction.

### 3. Publication des événements

```java
@Component
@RequiredArgsConstructor
public class OutboxPublisher {

    private final OutboxRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelay = 5000)
    public void publishEvents() {

        List<OutboxEvent> events = repository.findByPublishedFalse();

        for (OutboxEvent event : events) {
            try {
                kafkaTemplate.send(
                    "orders",
                    event.getAggregateId(),
                    event.getPayload()
                ).get();

                event.setPublished(true);
                repository.save(event);

            } catch (Exception e) {
                // L'événement reste non publié.
                // Il sera retenté lors du prochain passage.
            }
        }
    }
}
```

## Gestion des erreurs

| Situation | Comportement |
|---|---|
| Échec de sauvegarde métier | Rollback de la transaction |
| Échec d'enregistrement Outbox | Rollback de la transaction métier |
| Échec de publication Kafka | Événement conservé dans Outbox, publication retentée |
| Publication réussie | Événement marqué comme publié |

## Points importants

- **Atomicité locale** : données métier et événement Outbox sont enregistrés dans la même transaction.
- **Résilience** : un arrêt de Kafka n'entraîne pas la perte de l'événement.
- **Retry** : les événements non publiés sont retentés.
- **Idempotence** : le consommateur doit pouvoir gérer les doublons.
- **Ordonnancement** : prévoir une stratégie si l'ordre des événements est important.
- **Concurrence** : prévoir un mécanisme de réservation des événements pour éviter que plusieurs Publishers traitent le même événement.

**À retenir :** le Transactional Outbox ne cherche pas à annuler la transaction métier lorsque Kafka est indisponible. Il garantit que l'événement à publier est durablement enregistré avec les données métier, puis assure sa publication ultérieure.