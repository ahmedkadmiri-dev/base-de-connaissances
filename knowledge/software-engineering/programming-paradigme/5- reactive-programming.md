\# Programmation réactive (Reactive Programming)



\## Définition



La \*\*programmation réactive\*\* est un paradigme basé sur le traitement asynchrone et non bloquant de flux de données (\*Data Streams\*).



Elle permet de traiter des événements et des résultats au fur et à mesure de leur disponibilité, sans bloquer le thread pendant les opérations d'attente.



\*\*Objectifs :\*\*

\- Améliorer la gestion des opérations I/O.

\- Supporter un grand nombre de requêtes concurrentes.

\- Optimiser l'utilisation des threads et des ressources.

\- Traiter des flux de données en continu.



\## Concepts fondamentaux



| Concept | Définition |

|---|---|

| Data Stream | Flux de données ou d'événements dans le temps. |

| Asynchronous | Le résultat est disponible ultérieurement. |

| Non-blocking | Le thread appelant n'attend pas la fin de l'opération. |

| Backpressure | Mécanisme de régulation du rythme de production des données. |

| Reactive Streams | Spécification standard pour le traitement des flux réactifs. |



\## Spring WebFlux et Project Reactor



\*\*Spring WebFlux\*\* est le framework web réactif de Spring. Il s'appuie notamment sur \*\*Project Reactor\*\*.



| Type | Description |

|---|---|

| `Mono<T>` | Flux asynchrone contenant zéro ou un élément. |

| `Flux<T>` | Flux asynchrone contenant zéro à plusieurs éléments. |



\### Exemple d'implémentation



\*\*Controller :\*\*



```java

@RestController

@RequestMapping("/api/users")

@RequiredArgsConstructor

public class UserController {



&#x20;   private final UserService userService;



&#x20;   @GetMapping("/{id}")

&#x20;   public Mono<User> findById(@PathVariable Long id) {

&#x20;       return userService.findById(id);

&#x20;   }



&#x20;   @GetMapping

&#x20;   public Flux<User> findAll() {

&#x20;       return userService.findAll();

&#x20;   }

}

```



\*\*Service :\*\*



```java

@Service

@RequiredArgsConstructor

public class UserService {



&#x20;   private final UserRepository userRepository;



&#x20;   public Mono<User> findById(Long id) {

&#x20;       return userRepository.findById(id);

&#x20;   }



&#x20;   public Flux<User> findAll() {

&#x20;       return userRepository.findAll();

&#x20;   }

}

```



Le repository doit utiliser une technologie réactive, par exemple \*\*Spring Data R2DBC\*\*, pour éviter les accès JDBC bloquants.



\## Technologies associées



\- \*\*Spring WebFlux\*\* : framework web réactif.

\- \*\*Project Reactor\*\* : bibliothèque réactive (`Mono`, `Flux`).

\- \*\*Reactive Streams\*\* : spécification des flux réactifs.

\- \*\*R2DBC\*\* : accès réactif aux bases de données relationnelles.



\*\*À retenir :\*\* la programmation réactive repose sur l'asynchronisme, le non-blocage et le traitement de flux. Utiliser WebFlux seul ne garantit pas une application non bloquante : toute la chaîne de traitement doit être compatible avec le modèle réactif.

