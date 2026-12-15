
# Service Discovery

## Définition

Le **Service Discovery** est un mécanisme permettant aux microservices de découvrir automatiquement les instances disponibles d'un service, sans configurer manuellement leurs adresses réseau.

Il repose généralement sur un **Service Registry**, registre centralisé qui conserve les informations des instances (adresse IP, port, état).

- **Service Registry** : enregistre et maintient les instances disponibles.
- **Service Discovery** : permet aux consommateurs de rechercher ces instances.

## Fonctionnement

1. Un microservice démarre et s'enregistre dans le Service Registry.
2. Le registre conserve ses informations (IP, port, disponibilité).
3. Un consommateur recherche le service dont il a besoin.
4. Le registre retourne les instances disponibles.
5. Le consommateur sélectionne une instance pour communiquer avec elle.

## Types de Service Discovery

- **Client-Side Discovery** : le consommateur interroge directement le registre et sélectionne une instance. Exemple : Eureka avec Spring Cloud LoadBalancer.
- **Server-Side Discovery** : un intermédiaire reçoit la requête, découvre une instance et lui transmet le trafic. Exemple : Kubernetes Service.

## Enregistrement et disponibilité

- **Registration** : enregistrement d'une instance au démarrage.
- **Heartbeat** : signal périodique indiquant que l'instance est active.
- **Health Check** : vérification de l'état de santé.
- **Deregistration** : suppression de l'instance lorsqu'elle s'arrête.
- **TTL (Time To Live)** : durée de validité d'une inscription avant expiration.

## Exemple avec Spring Cloud Netflix Eureka

Eureka fournit le Service Registry et le client permettant aux microservices de s'enregistrer et de se découvrir.

### 1. Eureka Server (Service Registry)

Dépendance Maven :

```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-eureka-server</artifactId>
</dependency>
```

Classe principale :

```java
@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServerApplication.class, args);
    }
}
```

Configuration `application.yml` :

```yaml
server:
  port: 8761

spring:
  application:
    name: discovery-server

eureka:
  client:
    register-with-eureka: false
    fetch-registry: false
```

### 2. Service Provider (enregistrement)

Dépendance Maven :

```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
</dependency>
```

Configuration `application.yml` :

```yaml
spring:
  application:
    name: account-service

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```

Au démarrage, `account-service` s'enregistre automatiquement auprès d'Eureka.

### 3. Service Consumer (découverte)

Configuration d'un `WebClient` avec Spring Cloud LoadBalancer :

```java
@Bean
@LoadBalanced
public WebClient.Builder webClientBuilder() {
    return WebClient.builder();
}
```

Appel du service :

```java
@Service
@RequiredArgsConstructor
public class AccountClient {

    private final WebClient.Builder webClientBuilder;

    public Mono<String> getAccount(Long id) {
        return webClientBuilder.build()
                .get()
                .uri("http://account-service/accounts/{id}", id)
                .retrieve()
                .bodyToMono(String.class);
    }
}
```

Le nom logique `account-service` est résolu grâce à Eureka. Spring Cloud LoadBalancer sélectionne une instance disponible.

## Service Discovery vs Load Balancing

| Service Discovery | Load Balancing |
|---|---|
| Découvre les instances disponibles. | Sélectionne une instance cible. |
| Fournit les informations des instances. | Répartit les requêtes entre les instances. |
| Exemple : Eureka, Consul. | Exemple : Spring Cloud LoadBalancer, HAProxy. |

## Technologies

- **Eureka** : Service Registry de Spring Cloud Netflix.
- **Consul** : découverte de services et gestion de configuration.
- **Kubernetes DNS** : découverte native des Services Kubernetes.
- **etcd** : stockage distribué utilisé notamment par Kubernetes.
- **Apache ZooKeeper** : coordination distribuée et gestion de métadonnées.

## Concepts associés

- Load Balancing
- API Gateway
- Health Check
- Centralized Configuration
- Kubernetes Service
