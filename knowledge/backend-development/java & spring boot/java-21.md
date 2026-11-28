## Bloc Java 21 — Concurrence et productivité (version finale LTS)

Java 21 est la version sur laquelle Spring Boot 3.2+ s'appuie pour activer les threads virtuels, et c'est aussi une compétence clé souvent évaluée lors des entretiens pour un poste de Tech Lead. Ce bloc se concentre sur les **fonctionnalités finalisées** ; les fonctionnalités en preview (Structured Concurrency, Scoped Values, String Templates) sont à connaître, mais il faut savoir qu'elles **ne sont pas encore utilisables en production**.


### 1. Virtual Threads (JEP 444, finalisé)

**En une phrase** : Threads légers gérés par la JVM ; lorsqu'un thread virtuel est bloqué sur une I/O, la JVM le « démonte » du thread porteur, permettant ainsi à un petit nombre de threads porteurs d'exécuter des millions de threads virtuels.

**Problème résolu** : Les threads plateforme (Platform Threads) sont coûteux (pile par défaut ~1 Mo), on ne peut en créer que quelques milliers, et lors d'un blocage I/O, le thread est gaspillé. Les développeurs ont donc été contraints d'adopter des modèles asynchrones complexes (callbacks, CompletableFuture) pour contourner le problème.

**Utilité concrète** : Les applications à forte concurrence et à prédominance I/O (appels HTTP, requêtes en base de données, lecture de fichiers) peuvent conserver un **code bloquant simple** tout en obtenant un débit élevé. Dans les entretiens, on demande souvent « comment améliorer le débit de l'API sans passer au réactif » — c'est exactement le cas d'usage des threads virtuels.

**Exemple** :
```java
// Créer un thread virtuel par tâche (recommandé)
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> fetchFromApi(1));
    executor.submit(() -> fetchFromApi(2));
}

// Création directe
Thread vt = Thread.ofVirtual()
    .name("io-worker")
    .start(() -> fetchFromApi(3));
```

**Activation dans Spring Boot 3.2+** :
```yaml
spring:
  threads:
    virtual:
      enabled: true
```

Après activation, Tomcat/Jetty utilisent des threads virtuels pour traiter les requêtes, et `@Async` bascule également par défaut sur un exécuteur de threads virtuels.

**Pièges d'entretien (les plus importants)** :
- **Ne pas mettre en pool les threads virtuels**. Ils sont peu coûteux à créer, il faut « un par tâche ». Les mettre en pool revient à revenir au modèle des threads plateforme et peut provoquer un blocage.
- **Les blocs `synchronized` provoquent un « pinning »**. Lorsqu'un thread virtuel est bloqué à l'intérieur d'un bloc `synchronized`, il ne peut pas être démonté, bloquant ainsi le thread porteur. Il faut privilégier `ReentrantLock` ou réduire la portée des blocs `synchronized`. JDK 24 (JEP 491) a atténué ce problème, mais sous Java 21, c'est un vrai risque.
- **Inadapté aux tâches CPU-bound**. Lors de calculs, les threads virtuels occupent toujours le thread porteur ; en créer davantage n'augmentera pas la puissance CPU.
- **La sécurité des threads ne change pas**. Les threads virtuels partagent la mémoire ; les règles JMM (synchronized, volatile, atomiques) restent valables.

**Réponse en 30 secondes** : « Les threads virtuels sont des threads légers gérés par la JVM. Lorsqu'ils sont bloqués sur une I/O, ils sont démontés du thread porteur, ce qui permet d'obtenir une concurrence élevée avec du code bloquant simple. Le cas d'usage typique est le serveur Web avec beaucoup d'I/O. Trois pièges : ne pas les mettre en pool, éviter les blocs `synchronized` longs, ne pas les utiliser pour du CPU-bound. »


### 2. Pattern Matching for switch (JEP 441, finalisé)

**En une phrase** : Le `switch` peut effectuer un dispatch par type, avec `when` pour ajouter des conditions de garde, et le compilateur vérifie l'exhaustivité.

**Problème résolu** : L'ancien `switch` ne pouvait traiter que des constantes, et pour dispatcher selon le type, il fallait enchaîner `if (x instanceof A)` avec des castings. Java 21 permet d'écrire le dispatch par type et la déconstruction directement dans le `switch`.

**Utilité concrète** : Traitement de hiérarchies scellées (résultat, état), handlers, parsers. Combiné avec les Sealed Classes, le compilateur peut vérifier que tous les cas sont couverts.

**Exemple** :
```java
static String render(Object o) {
    return switch (o) {
        case Integer i -> "int=" + i;
        case String s when s.isBlank() -> "<empty>";  // garde
        case String s -> "str='" + s + "'";
        case null -> "<null>";  // null explicite
        default -> "autre";
    };
}
```

**Pièges d'entretien** :
- **L'ordre des case est important** : le premier qui correspond gagne. Les cas spécifiques doivent précéder les cas généraux, sinon le compilateur signale une « domination ».
- **Un switch avec patterns doit être exhaustif**, même utilisé comme instruction. Avec un `Object`, un `default` est obligatoire, sinon erreur de compilation.
- **`null` doit être traité explicitement** via `case null`, sinon une NullPointerException est levée.

**Réponse en 30 secondes** : « Le pattern matching for switch permet d'écrire le dispatch par type et les conditions de garde directement dans le switch. Combiné avec les Sealed Classes, il garantit l'exhaustivité. Attention à l'ordre des case et au traitement explicite de null. »


### 3. Record Patterns (JEP 440, finalisé)

**En une phrase** : Déconstruction des composants d'un Record dans un `instanceof` ou un `case`, sans appeler les accesseurs.

**Problème résolu** : Pour extraire les champs d'un Record, il fallait d'abord faire un pattern matching sur le type, puis appeler les accesseurs un par un.

**Utilité concrète** : Traitement de données imbriquées (par exemple `Point(Point x, Point y)`), associé au switch pour un traitement déclaratif.

**Exemple** :
```java
record Point(int x, int y) {}

static String quadrant(Object o) {
    return switch (o) {
        case Point(int x, int y) when x == 0 && y == 0 -> "origin";
        case Point(int x, int y) when x >= 0 && y >= 0 -> "Q1";
        case Point(var x, var y) -> "autre";  // var aussi possible
        default -> "n/a";
    };
}
```

**Piège d'entretien** : **Seuls les Records peuvent être déconstruits**. Sur une classe classique, le compilateur indique `deconstruction patterns can only be applied to records`.

**Réponse en 30 secondes** : « Les Record Patterns permettent de déconstruire directement les composants d'un Record dans un switch ou un instanceof, sans appeler les accesseurs. Seuls les Records sont concernés. C'est très pratique pour traiter des données imbriquées. »


### 4. Sequenced Collections (JEP 431, finalisé)

**En une phrase** : La hiérarchie des collections ajoute des interfaces avec un ordre de parcours défini, unifiant `getFirst()` / `getLast()` / `reversed()`.

**Problème résolu** : Auparavant, pour obtenir le premier/dernier élément, il fallait utiliser `list.get(0)` / `list.get(list.size()-1)`, ou `deque.getFirst()`, ou `sortedSet.first()` — l'API n'était pas unifiée.

**Utilité concrète** : Manipulation d'éléments en tête et en queue de listes, ensembles ordonnés, maps ordonnées, avec inversion d'ordre.

**Exemple** :
```java
List<String> list = new ArrayList<>(List.of("a", "b", "c"));
list.getFirst();      // "a"
list.getLast();       // "c"
list.reversed();      // vue inversée [c, b, a] (live view)
```

**Interfaces clés** : `SequencedCollection`, `SequencedSet`, `SequencedMap`. Les implémentations existantes (`ArrayList`, `LinkedHashSet`, `LinkedHashMap`, etc.) implémentent automatiquement ces interfaces.

**Piège d'entretien** : `reversed()` retourne une **vue**, pas une copie. Modifier la vue affecte la collection originale. `SortedSet` ne supporte pas `addFirst()` / `addLast()` (car l'ordre est déterminé par le comparateur).

**Réponse en 30 secondes** : « Sequenced Collections unifient les opérations en tête et en queue des collections ordonnées : getFirst, getLast, reversed. reversed retourne une vue live, pas une copie. Attention, SortedSet ne supporte pas l'insertion explicite en position. »


### 5. Statut des fonctionnalités en preview (questions pièges en entretien)

Java 21 contient plusieurs fonctionnalités importantes **encore en preview**, à ne surtout pas présenter comme « prêtes pour la production » en entretien :

| Fonctionnalité | Statut Java 21 | Remarque |
|---|---|---|
| Structured Concurrency | Preview (JEP 453) | Simplifie l'orchestration de tâches liées, pas encore finalisé |
| Scoped Values | Preview (JEP 446) | Alternative à ThreadLocal, pas encore finalisé |
| String Templates | Preview (JEP 430) | Interpolation de chaînes, retiré dans les versions ultérieures, pas finalisé |

**Réponse en 30 secondes** : « Java 21 finalise les Virtual Threads, le Pattern Matching for switch et les Record Patterns. Structured Concurrency et Scoped Values sont en preview, il faut le préciser en entretien — ils ne sont pas encore prêts pour la production. »


### Synthèse d'entretien — Java 21 en 5 phrases

1. **Virtual Threads** : concurrence élevée avec du code bloquant simple, adapté aux I/O, ne pas mettre en pool, attention au pinning avec `synchronized`.
2. **Pattern Matching for switch** : dispatch par type + garde `when`, exhaustivité vérifiée à la compilation, ordre des case important.
3. **Record Patterns** : déconstruction des Records, traitement déclaratif des données imbriquées, uniquement pour les Records.
4. **Sequenced Collections** : getFirst/getLast/reversed unifiés, `reversed()` est une vue live.
5. **Preview ≠ finalisé** : Structured Concurrency, Scoped Values, String Templates sont en preview dans Java 21, à ne pas confondre avec des fonctionnalités finalisées.

---

**Bloc suivant** : **Spring Boot 3** (migration Jakarta, Security 6, breaking changes) ou **Spring Boot 4** (modularisation, Jackson 3, JSpecify, virtual threads par défaut). Dites-moi lequel vous voulez.