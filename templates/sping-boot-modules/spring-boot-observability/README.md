# Spring Boot Observability

Module d'observabilité pour les applications Spring Boot, basé sur **OpenTelemetry**, **Micrometer** et **Spring Boot Actuator**.

## Fonctionnalités

Le module fournit les mécanismes communs d'observabilité :

- **Distributed Tracing** : instrumentation des requêtes et propagation des traces entre microservices.
- **Metrics** : collecte et exposition des métriques applicatives et système via Micrometer.
- **Health Checks** : vérification de l'état de santé de l'application et de ses dépendances via Actuator.
- **Monitoring** : exposition des informations de supervision via les endpoints Actuator.

## Technologies

- Java 21
- Spring Boot 4.1.2
- OpenTelemetry
- Micrometer Tracing
- Micrometer Metrics
- Spring Boot Actuator

## Installation

Ajouter la dépendance suivante dans le `pom.xml` du microservice :

```xml
<dependency>
    <groupId>com.example</groupId>
    <artifactId>spring-boot-observability</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Configuration

### Distributed Tracing

Configuration de l'instrumentation, de la propagation des traces et de leur export via OTLP :

```properties
# Échantillonnage des traces
management.tracing.sampling.probability=1.0

# Endpoint OTLP pour l'export des traces
management.opentelemetry.tracing.export.otlp.endpoint=http://localhost:4318/v1/traces
```

### Metrics

Activation de la collecte et configuration de l'export des métriques via OTLP :

```properties
# Activation de l'export OTLP des métriques
management.otlp.metrics.export.enabled=true

# Endpoint OTLP pour l'export des métriques
management.otlp.metrics.export.url=http://localhost:4318/v1/metrics
```

### Actuator

Configuration des endpoints de supervision :

```properties
# Endpoints exposés
management.endpoints.web.exposure.include=health,info,metrics

# Détails du Health Check
management.endpoint.health.show-details=when_authorized
```

## Export et intégration

Le module fournit les mécanismes de collecte, d'instrumentation, d'exposition et de propagation des données d'observabilité, sans imposer de plateforme de stockage ou de visualisation.

Chaque microservice est responsable du choix et de l'ajout des dépendances nécessaires à l'export des données vers les outils souhaités.

| Signal | Solutions possibles |
|---|---|
| Tracing | Jaeger, Grafana Tempo, OpenTelemetry Collector |
| Metrics | Prometheus, OTLP, autres registres Micrometer |
| Logs | Loki, Elasticsearch, OpenTelemetry Collector |

Les dépendances spécifiques aux exporters doivent être ajoutées directement dans le microservice consommateur.

### Exemple de répartition

- **Microservice A** : traces vers Grafana Tempo et métriques vers Prometheus.
- **Microservice B** : traces et métriques vers OpenTelemetry Collector via OTLP.
- **Microservice C** : traces vers Jaeger et logs vers Elasticsearch.

Le module centralise les mécanismes d'observabilité, tandis que chaque microservice conserve la liberté de choisir ses exporters, ses endpoints et ses plateformes de visualisation.

## Endpoints Actuator

| Endpoint | Description |
|---|---|
| `/actuator/health` | État de santé de l'application et de ses dépendances |
| `/actuator/info` | Informations sur l'application |
| `/actuator/metrics` | Métriques disponibles |

Les endpoints supplémentaires dépendent des dépendances d'export ajoutées par le microservice, par exemple `/actuator/prometheus` avec le registre Prometheus.