# Java 8 — Cours Compact Complet (Format Entretien Tech Lead)

Chaque notion suit le format : **En une phrase → Problème résolu → Utilité concrète → Exemple → Piège entretien → Réponse 30 s**.

---

## 1. Lambda Expressions

**En une phrase** : Une fonction anonyme passée comme valeur, qui permet de traiter le comportement comme un paramètre.

**Problème résolu** : Avant Java 8, passer un comportement nécessitait une classe anonyme verbeuse (5–10 lignes) pour une seule méthode. Exemple : `new Comparator<Client>() { public int compare(...) {...} }`.

**Utilité concrète** : Base de toute l'API moderne (Stream, Optional, CompletableFuture, Spring). Un Tech Lead l'utilise pour rendre le code déclaratif et réduire le bruit syntaxique.

**Exemple** :
```java
// Avant
Collections.sort(clients, new Comparator<Client>() {
    public int compare(Client a, Client b) { return a.getNom().compareTo(b.getNom()); }
});

// Après
clients.sort((a, b) -> a.getNom().compareTo(b.getNom()));
```

**Piège entretien** : Une lambda n'a pas de type propre — elle nécessite une **interface fonctionnelle** comme cible (target typing). `var f = x -> x + 1;` ne compile pas.

**Réponse 30 s** : « Une lambda est une implémentation concise d'une interface fonctionnelle. Elle capture les variables effectivement finales de son scope. Elle ne remplace pas une classe anonyme quand il y a plusieurs méthodes ou un état. »

---

## 2. Functional Interfaces

**En une phrase** : Une interface avec **une seule méthode abstraite** (SAM), cible d'une lambda ou d'une method reference.

**Problème résolu** : Donner un type stable aux lambdas. Sans contrat, impossible de typer `x -> x + 1`.

**Utilité concrète** : `Predicate`, `Function`, `Consumer`, `Supplier`, `BiFunction`, `UnaryOperator`, `BinaryOperator` couvrent 90 % des besoins. Spring en dépend partout (`@Bean`, `HandlerInterceptor`, `Converter`).

**Exemple** :
```java
@FunctionalInterface
interface Validateur<T> {
    boolean valider(T t);           // une seule méthode abstraite
    default Validateur<T> and(Validateur<T> other) { // default autorisé
        return t -> this.valider(t) && other.valider(t);
    }
}

Validateur<Client> majeur = c -> c.getAge() >= 18;
Validateur<Client> solvable = c -> c.getSolde() > 0;
Validateur<Client> ok = majeur.and(solvable);
```

**Tableau des interfaces standard** :

| Interface | Signature | Usage |
|---|---|---|
| `Predicate<T>` | `boolean test(T)` | Filtre |
| `Function<T,R>` | `R apply(T)` | Transformation |
| `Consumer<T>` | `void accept(T)` | Action |
| `Supplier<T>` | `T get()` | Fournisseur |
| `BiFunction<T,U,R>` | `R apply(T,U)` | Transformation à 2 args |
| `UnaryOperator<T>` | `T apply(T)` | Transformation même type |
| `BinaryOperator<T>` | `T apply(T,T)` | Réduction |

**Piège entretien** : `@FunctionalInterface` n'est **pas obligatoire** mais garantit à la compilation qu'il n'y a qu'une méthode abstraite. Les méthodes `default` et `static` ne comptent pas.

**Réponse 30 s** : « Une interface fonctionnelle a une seule méthode abstraite. `@FunctionalInterface` est une sécurité de compilation. Les interfaces standard couvrent les cas courants ; on crée une interface custom quand le nom métier apporte de la lisibilité. »

---

## 3. Method References

**En une phrase** : Sucre syntaxique pour une lambda qui ne fait qu'appeler une méthode existante.

**Problème résolu** : `x -> System.out.println(x)` est du bruit quand `System.out::println` suffit.

**Utilité concrète** : Lisibilité dans les pipelines Stream (`Client::getNom`, `String::toUpperCase`).

**Exemple** :
```java
// 4 formes
Function<String, Integer> parse = Integer::parseInt;       // méthode statique
Function<Client, String> nom = Client::getNom;             // instance sur paramètre
Supplier<List<String>> liste = ArrayList::new;             // constructeur
Consumer<String> print = System.out::println;              // objet particulier
```

**Piège entretien** : `Client::getNom` (instance sur paramètre) et `client::getNom` (instance sur objet capturé) sont différents. Le premier attend un `Client` en argument ; le second capture un `client` précis.

**Réponse 30 s** : « Une method reference est une lambda qui délègue à une méthode existante. Quatre formes : statique, instance sur paramètre, instance sur objet capturé, constructeur. On l'utilise quand elle rend le code plus lisible qu'une lambda équivalente. »

---

## 4. Default et Static Methods dans les Interfaces

**En une phrase** : Permettre aux interfaces d'avoir des méthodes **implémentées** sans casser les implémentations existantes.

**Problème résolu** : Ajouter `stream()` ou `forEach()` à `Collection` sans casser des millions de classes existantes. Avant, impossible sans classe abstraite.

**Utilité concrète** : Évolution des API (Stream sur Collection). Composition de comportements (`Comparator.thenComparing`, `Predicate.and`).

**Exemple** :
```java
interface Exportateur {
    String exporter(Client c);
    default String exporterTout(List<Client> clients) {  // méthode default
        return clients.stream().map(this::exporter).collect(Collectors.joining("\n"));
    }
    static Exportateur csv() { return c -> c.getId() + ";" + c.getNom(); }
}
```

**Gestion des conflits d'héritage** : Si deux interfaces fournissent une méthode `default` de même signature, la classe **doit** redéfinir la méthode (sinon erreur de compilation). Règle : classe > interface la plus spécifique > conflit explicite.

**Piège entretien** : Une méthode `default` ne peut pas accéder à l'état d'instance (pas de champs). Elle n'a accès qu'aux méthodes de l'interface.

**Réponse 30 s** : « Les méthodes default permettent d'enrichir une interface sans casser les implémentations. Les conflits doivent être résolus explicitement dans la classe. Les méthodes static d'interface sont des utilitaires associés à l'interface, non hérités. »

---

## 5. Stream API

**En une phrase** : Pipeline déclaratif de traitement de collections, avec **lazy evaluation** et **opérations chaînées**.

**Problème résolu** : Boucles `for` avec `if` imbriqués, variables temporaires, code impératif difficile à lire et à paralléliser.

**Utilité concrète** : Filtrage, transformation, agrégation, groupement de données métier. Base de tout code Spring Data / service moderne.

**Exemple** :
```java
// Objectif : noms des clients majeurs solvables, triés, sans doublon
List<String> noms = clients.stream()
    .filter(c -> c.getAge() >= 18)
    .filter(c -> c.getSolde() > 0)
    .map(Client::getNom)
    .distinct()
    .sorted()
    .collect(Collectors.toList());   // Java 8 : Collectors.toList(), pas Stream.toList()
```

**Opérations** :

| Type | Exemples | Caractéristique |
|---|---|---|
| Intermédiaires | `filter`, `map`, `flatMap`, `sorted`, `distinct`, `limit`, `skip`, `peek` | Lazy, retournent un Stream |
| Terminales | `forEach`, `collect`, `count`, `reduce`, `anyMatch`, `findFirst` | Déclenchent l'évaluation |

**Lazy evaluation** : Sans opération terminale, rien ne s'exécute. Un Stream ne peut être consommé qu'**une seule fois**.

**Piège entretien** : Un Stream n'est pas une Collection. Il ne stocke pas de données, il les traverse. Réutiliser un Stream consommé → `IllegalStateException`.

**Réponse 30 s** : « Un Stream est un pipeline lazy : les opérations intermédiaires ne s'exécutent qu'à l'appel d'une opération terminale. Il ne peut être consommé qu'une fois. `map` transforme, `flatMap` aplatit, `filter` sélectionne. On utilise `collect(Collectors.toList())` en Java 8. »

---

## 6. Optional

**En une phrase** : Conteneur qui rend **explicite dans la signature** qu'une valeur peut être absente.

**Problème résolu** : `null` silencieux → `NullPointerException` à distance. Aucun contrat sur l'absence de valeur.

**Utilité concrète** : Retour de méthodes `findById` dans Spring Data, contrats d'API de service, chaînage sécurisé.

**Exemple** :
```java
Optional<Client> client = repository.findById(42L);
String nom = client
    .map(Client::getNom)
    .orElse("Inconnu");

// Lever une exception métier si absent
Client c = repository.findById(42L)
    .orElseThrow(() -> new ClientIntrouvableException(42L));
```

**Règles d'usage** :
- **Oui** : type de retour de méthode.
- **Non** : paramètre de méthode, champ de classe, élément de collection.
- **Jamais** : `optional.get()` sans `isPresent()` (équivalent à un null check déguisé).

**Piège entretien** : `Optional` n'est **pas** sérialisable et n'est **pas** fait pour les champs d'entité JPA. En Spring, il est fait pour les retours de repository/service.

**Réponse 30 s** : « Optional rend explicite l'absence de valeur dans la signature. `map` chaîne les transformations, `orElseThrow` lève une exception métier. On ne l'utilise pas en paramètre ni en champ. `get()` sans vérification est une anti-pratique. »

---

## 7. Collectors

**En une phrase** : Utilitaires de l'opération terminale `collect` pour transformer un Stream en collection, map, agrégat.

**Problème résolu** : Réimplémenter à la main le regroupement, le comptage, la jointure, à chaque fois.

**Utilité concrète** : Rapports, statistiques, indexation, groupements métier. Base des traitements de données en service.

**Exemple** :
```java
// Liste
List<Client> liste = clients.stream().collect(Collectors.toList());

// Map id → nom
Map<Long, String> index = clients.stream()
    .collect(Collectors.toMap(Client::getId, Client::getNom));

// Groupement par ville
Map<String, List<Client>> parVille = clients.stream()
    .collect(Collectors.groupingBy(Client::getVille));

// Partition binaire
Map<Boolean, List<Client>> majeurs = clients.stream()
    .collect(Collectors.partitioningBy(c -> c.getAge() >= 18));

// Statistiques
IntSummaryStatistics stats = clients.stream()
    .collect(Collectors.summarizingInt(Client::getAge));
```

**Tableau des principaux Collectors** :

| Collector | Résultat |
|---|---|
| `toList` / `toSet` | Collection |
| `toMap(k, v)` | Map (attention aux doublons : `toMap(k, v, (a,b) -> a)`) |
| `groupingBy` | `Map<K, List<T>>` |
| `partitioningBy` | `Map<Boolean, List<T>>` |
| `joining(", ")` | String |
| `mapping` | Transformation dans un groupingBy |
| `counting` | `Map<K, Long>` |
| `summarizingInt` | Statistiques (min, max, sum, avg, count) |
| `collectingAndThen` | Transformation post-collecte |

**Piège entretien** : `toMap` lève `IllegalStateException` en cas de clé dupliquée sans fonction de fusion. Toujours fournir `(a, b) -> a` ou `(a, b) -> b` explicitement.

**Réponse 30 s** : « Les Collectors couvrent listes, sets, maps, groupements et statistiques. `groupingBy` et `partitioningBy` sont les plus utilisés en métier. `toMap` exige une fonction de fusion si les clés peuvent être dupliquées. »

---

## 8. Date Time API

**En une phrase** : API immutable et thread-safe pour les dates, en remplacement de `Date`/`Calendar`.

**Problème résolu** : `java.util.Date` est mutable, non thread-safe, et `Calendar` est verbeux. Les mois commencent à 0.

**Utilité concrète** : Toute logique métier de dates (échéances, calculs d'âge, formats d'affichage, fuseaux horaires).

**Exemple** :
```java
LocalDate aujourdhui = LocalDate.now();
LocalDate echeance = aujourdhui.plusMonths(12);

// Formatage
DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
String s = echeance.format(fmt);

// Parsing
LocalDate date = LocalDate.parse("15/03/2025", fmt);

// Comparaison
boolean avant = aujourdhui.isBefore(echeance);

// Durée
Duration d = Duration.between(instant1, instant2);
Period p = Period.between(dateDebut, dateFin);   // en années/mois/jours

// Fuseau horaire
ZonedDateTime tokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
```

**Classes principales** :

| Classe | Rôle |
|---|---|
| `LocalDate` | Date sans heure |
| `LocalTime` | Heure sans date |
| `LocalDateTime` | Date + heure, sans fuseau |
| `ZonedDateTime` | Date + heure + fuseau |
| `Instant` | Timestamp UTC |
| `Duration` | Durée en secondes/nanos |
| `Period` | Durée en années/mois/jours |

**Piège entretien** : `LocalDateTime` **n'a pas de fuseau**. Ne jamais stocker un `LocalDateTime` pour un événement cross-timezone → utiliser `Instant` ou `ZonedDateTime`. En JPA, `Instant` est souvent préféré.

**Réponse 30 s** : « java.time est immutable et thread-safe. `LocalDate` pour les dates, `Instant` pour les timestamps UTC, `ZonedDateTime` pour les fuseaux. `Duration` pour les durées précises, `Period` pour les durées calendaires. On ne mélange jamais `LocalDateTime` et fuseaux. »

---

## 9. CompletableFuture

**En une phrase** : API de composition asynchrone, chaînage et orchestration de tâches.

**Problème résolu** : `Future` ne permet ni chaînage ni callbacks ni composition. Blocage sur `get()`.

**Utilité concrète** : Appels I/O parallèles (services externes, DB), orchestration, tolérance aux pannes, agrégation de résultats.

**Exemple** :
```java
// Lancer deux appels en parallèle et combiner
CompletableFuture<Client> fClient = CompletableFuture.supplyAsync(() -> clientService.get(id));
CompletableFuture<List<Credit>> fCredits = CompletableFuture.supplyAsync(() -> creditService.byClient(id));

CompletableFuture<Dossier> dossier = fClient.thenCombine(fCredits, Dossier::new);

// Gestion d'erreur
CompletableFuture<String> safe = CompletableFuture
    .supplyAsync(() -> appelRisque())
    .exceptionally(ex -> "valeur par défaut")
    .thenApply(String::toUpperCase);

// Attendre tout
CompletableFuture.allOf(f1, f2, f3).join();
```

**Opérations clés** :

| Méthode | Rôle |
|---|---|
| `supplyAsync` / `runAsync` | Lancer une tâche |
| `thenApply` | Transformer |
| `thenAccept` | Consommer |
| `thenRun` | Exécuter une action |
| `thenCompose` | Chaîner (flatMap) |
| `thenCombine` | Combiner 2 résultats |
| `exceptionally` / `handle` | Gérer les erreurs |
| `allOf` / `anyOf` | Agrégation |

**Piège entretien** : Le pool par défaut est `ForkJoinPool.commonPool()` — à éviter en production pour des I/O bloquantes. Toujours fournir un executor explicite.

**Réponse 30 s** : « CompletableFuture compose des tâches asynchrones. `thenApply` transforme, `thenCompose` chaîne, `thenCombine` combine. `exceptionally` gère les erreurs. On fournit toujours un executor dédié pour les I/O bloquantes ; le pool commun n'est pas dimensionné pour ça. »

---

## 10. Parallel Streams

**En une phrase** : Stream exécuté en parallèle via Fork/Join, pour exploiter plusieurs cœurs.

**Problème résolu** : Paralléliser un traitement de collection sans gérer manuellement les threads.

**Utilité concrète** : Calculs CPU-bound sur de grands volumes **uniquement**. Rarement pertinent pour des appels I/O.

**Exemple** :
```java
long count = clients.parallelStream()
    .filter(c -> c.getSolde() > 1000)
    .count();
```

**Quand l'utiliser** :
- Volume important (> 10 000 éléments).
- Calcul CPU-bound.
- Pas de dépendance entre éléments.
- Structure de données friendly (`ArrayList`, tableaux) — pas de `LinkedList`.

**Quand l'éviter** :
- Appels I/O (DB, HTTP) → utiliser `CompletableFuture` ou virtual threads.
- Petit volume → overhead Fork/Join supérieur au gain.
- État partagé mutable → risques de race conditions.

**Piège entretien** : `parallelStream()` utilise `ForkJoinPool.commonPool()` par défaut. Il n'est **pas** thread-safe si le traitement touche un état partagé. Attention à `ArrayList` mutable dans un `forEach` parallèle.

**Réponse 30 s** : « parallelStream parallélise via Fork/Join. Pertinent uniquement pour du CPU-bound sur grands volumes, avec des données sans état partagé. Inadapté aux I/O et aux petits volumes — l'overhead dépasse le gain. Pour les I/O, préférer CompletableFuture ou virtual threads. »

---

## Synthèse Entretien — Java 8 en 6 phrases

1. **Lambda + Functional Interfaces** : base de l'API fonctionnelle, une lambda implémente une interface à une seule méthode abstraite.
2. **Method References** : sucre syntaxique pour une lambda qui délègue à une méthode existante (4 formes).
3. **Default / Static methods** : évolution d'interface sans casser les implémentations, résolution explicite des conflits.
4. **Stream API** : pipeline lazy, une seule consommation, intermédiaires + terminales, `collect(Collectors.toList())` en Java 8.
5. **Optional** : contrat explicite sur l'absence de valeur, en retour de méthode uniquement.
6. **CompletableFuture / Parallel Streams** : asynchrone pour les I/O, parallélisme pour le CPU-bound, jamais l'inverse.

---

Prochain bloc au choix : **Java 17** (Records, Sealed, Pattern Matching, Switch Expressions, Text Blocks, `var`) ou **Spring Boot 3/4** (migrations, breaking changes). Dis-moi lequel.