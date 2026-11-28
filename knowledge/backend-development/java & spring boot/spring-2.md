Oui, vous avez raison. Le Spring Boot 2 mérite d'être traité comme un bloc à part entière, surtout dans une perspective d'entretien Tech Lead. Même si vous utilisez Spring Boot 3 au quotidien, comprendre ce qui a changé avec la version 2 permet d'expliquer les migrations et les choix d'architecture.

Voici le bloc Spring Boot 2, au format compact.

---

## Bloc Spring Boot 2 — La transition vers le moderne (2018–2023)

**Contexte** : Spring Boot 2 s'appuie sur Spring Framework 5. C'est la version qui a introduit le réactif, Micrometer et une refonte de l'Actuator. Elle est aujourd'hui en fin de support communautaire (juin 2023), mais toujours présente dans de nombreux projets d'entreprise .

### 1. Java 8 minimum et support de Java 9+

**En une phrase** : Spring Boot 2 exige Java 8 comme baseline et supporte Java 9 (puis 11 recommandé à partir de la 2.4).

**Problème résolu** : Spring Boot 1.x supportait Java 7. Le passage à Java 8 permet d'utiliser les lambdas et les Streams dans le framework lui-même.

**Utilité concrète** : Comprendre pourquoi certains projets legacy sont bloqués en Java 8 et ne peuvent pas simplement « upgrade Boot ». En entretien, cela permet de discuter des contraintes de migration.

**Piège entretien** : Spring Boot 2.7 est la dernière version de la branche 2.x. Le support communautaire est terminé depuis juin 2023, mais un support commercial étendu existe jusqu'à fin 2026 .

**Réponse 30 s** : « Spring Boot 2 exige Java 8 minimum. C'est la version qui a introduit WebFlux, Micrometer et la nouvelle architecture Actuator. Elle est en fin de vie communautaire, mais encore très présente en entreprise. »


### 2. Spring WebFlux et la programmation réactive

**En une phrase** : Spring Boot 2 introduit WebFlux, un stack web réactif non-bloquant basé sur Reactor (Mono/Flux), en alternative à Spring MVC.

**Problème résolu** : Spring MVC est bloquant (thread-per-request). Pour les applications à très forte concurrence et I/O intenses, le modèle bloquant consomme trop de threads.

**Utilité concrète** : APIs à très haut débit, streaming, passerelles. Mais en entretien Tech Lead, le point clé est de savoir **quand ne pas l'utiliser** : WebFlux complexifie le débogage, la sécurité, les transactions. Pour 90 % des applications métier, Spring MVC + Virtual Threads (Java 21) est un meilleur choix.

**Exemple** :
```java
@RestController
public class ClientController {
    @GetMapping("/clients/{id}")
    public Mono<Client> getClient(@PathVariable Long id) {
        return clientRepository.findById(id);  // retour réactif
    }
}
```

**Piège entretien** : Ne pas mélanger WebFlux et JPA bloquant. Un repository JPA dans un contrôleur WebFlux bloque l'event loop et détruit le bénéfice du réactif. Il faut soit du Spring Data R2DBC, soit rester en MVC.

**Réponse 30 s** : « WebFlux est le stack réactif de Spring Boot 2. Il brille pour les I/O intenses à très forte concurrence. Mais il complexifie le code et ne se marie pas avec JPA. Pour la plupart des applications, Spring MVC reste le choix par défaut, surtout avec les Virtual Threads de Java 21. »


### 3. Actuator repensé et Micrometer

**En une phrase** : Les endpoints Actuator sont déplacés sous `/actuator` et les métriques passent de CounterService/GaugeService à Micrometer, un façade de métriques multi-backend.

**Problème résolu** : L'ancien système de métriques était rigide et lié à des implémentations spécifiques. Micrometer permet d'exporter vers Prometheus, Datadog, Influx, etc. avec la même API.

**Utilité concrète** : Observabilité standardisée. En entretien, savoir que Micrometer est la couche d'abstraction (comme SLF4J pour les logs) est un point différenciant.

**Exemple** :
```yaml
# Exposition des endpoints
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
```

**Piège entretien** : Le chemin a changé. Avant Boot 2 : `/env`, `/health`. Après : `/actuator/env`, `/actuator/health` . Beaucoup de configurations legacy et de scripts de monitoring doivent être adaptés.

**Réponse 30 s** : « Spring Boot 2 déplace Actuator sous /actuator et remplace l'ancien système de métriques par Micrometer. Micrometer est une façade : on code contre son API et on choisit l'exportateur (Prometheus, Datadog…). C'est la base de l'observabilité moderne. »


### 4. HikariCP par défaut

**En une phrase** : Spring Boot 2 utilise HikariCP comme pool de connexions par défaut, remplaçant Tomcat JDBC.

**Problème résolu** : HikariCP est plus performant et plus simple à configurer que l'ancien pool par défaut.

**Utilité concrète** : Comprendre les logs de démarrage (« HikariPool-1 - Starting… ») et les propriétés de configuration (`spring.datasource.hikari.*`).

**Piège entretien** : Si une application Boot 1 migre vers Boot 2 et utilise Tomcat JDBC explicitement, il faut soit le retirer pour bénéficier de Hikari, soit accepter de garder l'ancien pool (non recommandé).

**Réponse 30 s** : « Spring Boot 2 passe à HikariCP par défaut. C'est le pool le plus performant du marché. Les propriétés de configuration changent : on passe de spring.datasource.tomcat.* à spring.datasource.hikari.*. »


### 5. Spring Security simplifié

**En une phrase** : Spring Boot 2 simplifie l'auto-configuration de Spring Security, notamment avec `WebSecurityConfigurerAdapter` (encore présent à l'époque) et le support OAuth2 natif.

**Problème résolu** : La configuration Security était verbeuse et sujette à erreurs. Boot 2 automatise les cas courants.

**Utilité concrète** : Comprendre l'évolution : Boot 2 → Security 5 (adapter), Boot 3 → Security 6 (SecurityFilterChain obligatoire). En entretien, savoir retracer cette évolution montre une vision historique.

**Exemple (Boot 2 / Security 5)** :
```java
@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter {
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests()
            .antMatchers("/public/**").permitAll()
            .anyRequest().authenticated()
            .and().httpBasic();
    }
}
```

**Piège entretien** : `WebSecurityConfigurerAdapter` est **déprécié** en Spring Security 5.7 et **supprimé** en Security 6 (Boot 3). Si un candidat ne connaît que l'ancienne approche, c'est un signal d'alerte. Si un candidat sait expliquer pourquoi elle a été supprimée (favoriser la composition via `SecurityFilterChain`), c'est un bon signal.

**Réponse 30 s** : « Spring Boot 2 simplifie Security mais conserve WebSecurityConfigurerAdapter. La vraie rupture arrive avec Boot 3 : l'adapter est supprimé au profit de SecurityFilterChain. En entretien, savoir expliquer cette transition est plus important que de connaître l'ancienne syntaxe. »


### 6. Changements de propriétés et de chemins

**En une phrase** : De nombreuses propriétés `spring.*` et chemins d'endpoints changent entre Boot 1 et Boot 2.

**Problème résolu** : Uniformisation et cohérence des configurations.

**Utilité concrète** : Toute migration Boot 1 → Boot 2 nécessite une revue des `application.properties`. Le migration guide officiel liste les renommages.

**Exemples de changements** :
- `server.context-path` → `server.servlet.context-path`
- `spring.jackson.serialization.write-dates-as-timestamps` passe à `true` par défaut (les dates sont sérialisées en timestamps, pas en ISO) 
- Templates Mustache : `.html` → `.mustache` 

**Piège entretien** : Le changement de sérialisation Jackson est un piège classique. Une API qui renvoyait des dates ISO peut soudainement renvoyer des timestamps numériques après migration. Il faut explicitement configurer `spring.jackson.serialization.write-dates-as-timestamps=false`.

**Réponse 30 s** : « La migration Boot 1 → Boot 2 casse beaucoup de propriétés et de chemins. Deux pièges classiques : Actuator sous /actuator et Jackson qui sérialise les dates en timestamps par défaut. Toujours vérifier le migration guide avant de migrer. »


### Synthèse Entretien — Spring Boot 2 en 5 phrases

1. **Java 8 baseline, WebFlux introduit** : la version qui ouvre Spring au réactif, mais Spring MVC reste le choix par défaut pour la majorité des cas.
2. **Micrometer + Actuator repensé** : observabilité standardisée, endpoints sous `/actuator`, métriques multi-backend.
3. **HikariCP par défaut** : pool de connexions performant, propriétés `spring.datasource.hikari.*`.
4. **Security simplifié mais pas encore réformé** : `WebSecurityConfigurerAdapter` encore présent, la vraie rupture arrive avec Boot 3.
5. **Fin de vie communautaire (2023)** : support commercial étendu jusqu'à fin 2026 , migration vers Boot 3 inévitable à moyen terme.


**Prochain bloc** : Spring Boot 3 (migration Jakarta, Security 6, breaking changes) ou Spring Boot 4 (modularisation, Jackson 3, JSpecify). Dis-moi lequel.