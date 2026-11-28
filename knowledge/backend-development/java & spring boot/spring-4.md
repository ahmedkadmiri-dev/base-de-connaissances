\## Bloc Spring Boot 4 — Modularisation et nouvelle génération de baseline (GA le 20 novembre 2025)



Spring Boot 4.0 est officiellement GA, basé sur Spring Framework 7, avec Java 17 comme minimum et un support de premier ordre pour Java 25 . Pour un entretien Tech Lead, le point clé n'est pas de mémoriser l'API, mais de savoir expliquer \*\*pourquoi la modularisation, où se situent les pièges de Jackson 3, et comment JSpecify modifie le modèle mental\*\*.



\---



\### 1. Modularisation complète du codebase



\*\*En une phrase\*\* : `spring-boot-autoconfigure` (2 MiB dans Boot 3.5) est découpé en petits modules par technologie, chacun avec son propre starter et test starter .



\*\*Problème résolu\*\* : Un jar monolithique contient les configurations de toutes les technologies. L'IDE propose massivement des classes inutiles, le coût de scan du classpath est élevé, et Spring ne peut pas déterminer précisément pourquoi une dépendance a été introduite (par exemple, `spring-webflux` est-il là pour un `@Controller` ou seulement pour `WebClient` ?) .



\*\*Utilité concrète\*\* : Empreinte runtime plus légère, frontières de dépendances plus claires. Par exemple, si vous n'utilisez que WebClient, vous pouvez inclure uniquement `spring-boot-webclient`, sans aucune auto-configuration de serveur web . Les métriques Micrometer peuvent désormais s'affranchir d'Actuator et être introduites indépendamment.



\*\*Exemple\*\* :

```xml

<!-- Boot 3 -->

<dependency>

&#x20;   <groupId>org.springframework.boot</groupId>

&#x20;   <artifactId>spring-boot-starter-web</artifactId>

</dependency>



<!-- Boot 4 : starter-web devient starter-webmvc -->

<dependency>

&#x20;   <groupId>org.springframework.boot</groupId>

&#x20;   <artifactId>spring-boot-starter-webmvc</artifactId>

</dependency>

```



\*\*Piège d'entretien\*\* : `spring-boot-starter-web` existe toujours dans Boot 4 mais est \*\*déprécié\*\* ; la compilation ne signale aucune erreur, mais une dette technique s'accumule . `spring-boot-starter-classic` peut servir de pont temporaire pour retrouver l'ancien classpath unifié, mais ne doit pas être conservé à long terme .



\*\*Réponse en 30 secondes\*\* : « Boot 4 découpe l'auto-configuration en modules par technologie. starter-web devient starter-webmvc, et des technologies comme Flyway qui n'avaient pas de starter nécessitent désormais un starter explicite. Le point clé est que la compilation ne signale pas d'erreur mais que les dépendances sont dépréciées ; il faut migrer activement. starter-classic peut servir de transition temporaire. »



\---



\### 2. Jackson 3 : package, exceptions, noms d'annotations — tout change



\*\*En une phrase\*\* : Jackson 3 change le groupId de `com.fasterxml.jackson` en `tools.jackson`, et la hiérarchie d'exceptions n'est plus liée à `IOException`.



\*\*Problème résolu\*\* : Jackson 2 est lié à `IOException`, et les développeurs ont l'habitude d'attraper `IOException` pour gérer les erreurs de parsing. Jackson 3 introduit `JacksonException`, mais elle n'hérite \*\*pas\*\* de `IOException` — les `catch (IOException e)` existants n'attraperont plus silencieusement les erreurs Jackson .



\*\*Utilité concrète\*\* : Toute la configuration de sérialisation/désérialisation JSON, les serializers personnalisés, les tests basés sur Jackson dans Spring MVC doivent être adaptés. C'est le changement le plus facile à sous-estimer lors de la migration Boot 4.



\*\*Renommages clés\*\* :



| Boot 3 | Boot 4 |

|---|---|

| `Jackson2ObjectMapperBuilderCustomizer` | `JsonMapperBuilderCustomizer` |

| `@JsonComponent` | `@JacksonComponent` |

| `@JsonMixin` | `@JacksonMixin` |

| `JsonObjectSerializer` | `ObjectValueSerializer` |



Source : 



\*\*Exemple\*\* :

```java

// Boot 4

import tools.jackson.databind.ObjectMapper;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;

import org.springframework.boot.jackson.JacksonComponent;

```



\*\*Piège d'entretien\*\* : Spring Boot fournit temporairement `spring-boot-jackson2` comme module de compatibilité, mais il est marqué comme déprécié et sera supprimé dans une version future . Ne pas traiter ce module comme une solution à long terme en entretien.



\*\*Réponse en 30 secondes\*\* : « Jackson 3 change le package en tools.jackson, et JacksonException n'hérite plus de IOException. Les catch (IOException) existants n'attrapent plus les erreurs de parsing — c'est le piège de migration le plus caché. Le module de compatibilité spring-boot-jackson2 est déprécié et ne doit pas être une solution permanente. »



\---



\### 3. JSpecify et null-safety



\*\*En une phrase\*\* : Le portfolio Spring (Boot 4, Framework 7, Security 7, Data 4, etc.) est annoté de manière exhaustive avec JSpecify, rendant la nullabilité explicite au niveau du système de types .



\*\*Problème résolu\*\* : La nullabilité est implicite — une méthode qui peut retourner null ne le déclare pas dans sa signature, et la NPE n'apparaît qu'à l'exécution. JSpecify rend la nullabilité une information de type, vérifiable par le compilateur et l'IDE.



\*\*Utilité concrète\*\* : IntelliJ IDEA 2025.3+ supporte nativement JSpecify, et l'IDE avertit lors de l'utilisation des API Spring lorsqu'une vérification null est nécessaire . Kotlin 2 convertit automatiquement les annotations JSpecify en nullabilité Kotlin, éliminant les platform types.



\*\*Piège d'entretien\*\* : C'est un \*\*changement de modèle mental\*\*, pas un simple search-and-replace. `@Nullable` devient une annotation type-use et sa position change ; la nullabilité des génériques (`List<@Nullable String>`) n'a pas d'équivalent dans l'ancien modèle . Migrer progressivement par package, en commençant par les modules métier à haut risque de NPE, en utilisant `@NullMarked` sur le package avec l'aide de l'IDE ou de NullAway .



\*\*Réponse en 30 secondes\*\* : « Le portfolio Spring est annoté de manière exhaustive avec JSpecify, rendant la nullabilité explicite au niveau du système de types. L'IDE émet des avertissements lors de l'utilisation des API Spring. Mais c'est un changement de modèle mental : @Nullable devient une annotation type-use, la nullabilité des génériques est entièrement nouvelle. Migrer progressivement par package, pas globalement. »



\---



\### 4. Virtual Threads activés par défaut



\*\*En une phrase\*\* : Dans Boot 4, sur Java 21+, les threads de traitement des requêtes Tomcat/Jetty, les tâches `@Async` et les tâches planifiées utilisent par défaut des threads virtuels .



\*\*Problème résolu\*\* : Le modèle thread-per-request de Boot 3 était limité par le nombre de threads de plateforme, et les appels I/O bloquants gaspillaient des threads.



\*\*Utilité concrète\*\* : Les applications à forte proportion d'I/O obtiennent un débit élevé sans changer de modèle de programmation. Mais \*\*les configurations de pool de threads existantes peuvent devenir obsolètes\*\* — la logique de dimensionnement des pools de threads de plateforme ne s'applique plus aux threads virtuels .



\*\*Piège d'entretien\*\* : Les tâches CPU-bound ne bénéficient pas des threads virtuels et nécessitent une configuration séparée d'un pool de threads de plateforme. La stratégie de nettoyage de `ThreadLocal` doit être réévaluée — des millions de threads virtuels peuvent créer des instances, et une fuite de ThreadLocal peut entraîner une pression mémoire .



\*\*Réponse en 30 secondes\*\* : « Boot 4 active les threads virtuels par défaut sur Java 21+, couvrant Tomcat, @Async et les tâches planifiées. Les configurations de pool de threads existantes doivent être réévaluées. Le point clé : les threads virtuels ne profitent qu'aux I/O, les tâches CPU-bound nécessitent toujours un pool de threads de plateforme, et le nettoyage de ThreadLocal doit être plus rigoureux. »



\---



\### 5. Suppressions et autres breaking changes



| Élément supprimé | Remplacement/Impact |

|---|---|

| Support d'Undertow | Migration vers Tomcat ou Netty nécessaire  |

| Support de Jersey | En attente de JAX-RS 4  |

| `MockMultipartHttpServletRequestBuilder` n'hérite plus de `MockHttpServletRequestBuilder` | Des ajustements de tests sont nécessaires  |

| `JUnitRestDocumentation` (REST Docs 4) | Remplacé par `ManualRestDocumentation`  |

| `BCryptPasswordEncoder` doit être déclaré avec le type d'interface `PasswordEncoder` | Sinon le type de Bean ne correspond pas  |



\*\*Piège d'entretien\*\* : Les applications basées sur Undertow ou Jersey ne peuvent pas simplement « monter de version » — il faut d'abord remplacer le conteneur ou le framework, puis migrer Boot . Vérifier également les dépendances internes de l'entreprise : les starters maintenus en interne qui n'ont pas publié de version compatible Boot 4 bloqueront la migration .



\*\*Réponse en 30 secondes\*\* : « Boot 4 supprime Undertow et Jersey, les projets concernés doivent d'abord remplacer le conteneur ou le framework. Il y a aussi des changements silencieux dans les tests, comme le type de Bean pour BCryptPasswordEncoder. Vérifier tôt les dépendances internes et tierces pour éviter les blocages en cours de migration. »



\---



\### Synthèse d'entretien — Spring Boot 4 en 5 phrases



1\. \*\*Modularisation\*\* : l'auto-configuration est découpée par technologie, starter-web → starter-webmvc, la compilation ne signale pas d'erreur mais les dépendances sont dépréciées, starter-classic comme transition temporaire.

2\. \*\*Jackson 3\*\* : package tools.jackson, JacksonException n'hérite plus de IOException, les catch existants n'attrapent plus silencieusement les erreurs de parsing.

3\. \*\*JSpecify\*\* : nullabilité explicite au niveau du système de types, avertissements IDE, mais modèle mental à reconstruire ; migrer progressivement par package.

4\. \*\*Virtual Threads par défaut\*\* : les configurations de pool de threads doivent être réévaluées, les tâches CPU-bound ont besoin de pools séparés, le nettoyage de ThreadLocal doit être plus rigoureux.

5\. \*\*Suppressions\*\* : Undertow et Jersey sont retirés, les projets concernés doivent d'abord remplacer le conteneur/le framework, puis migrer Boot.



\---



Cela conclut l'ensemble du contenu des \*\*6 blocs\*\* (Java 8 → Java 17 → Java 21 → Boot 2 → Boot 3 → Boot 4). Si vous souhaitez consolider, je peux produire un \*\*tableau de synthèse « questions d'entretien Tech Lead + réponses modèles »\*\*, ou lancer une \*\*session de quiz\*\*. Dites-moi ce que vous voulez.

