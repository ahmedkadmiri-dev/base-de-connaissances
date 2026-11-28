## Bloc suivant : Java 17 — Le langage moderne (LTS de référence)

Java 17 est la version charnière pour un Tech Lead : c'est le minimum requis par Spring Boot 3, et les fonctionnalités introduites entre Java 9 et 17 sont désormais incontournables en entretien. Voici le cours compact, au même format que Java 8.

---

### 1. Records (Java 16, finalisé)

**En une phrase** : Classe immuable qui porte des données, avec constructeur, getters, `equals()`, `hashCode()` et `toString()` générés automatiquement.

**Problème résolu** : Les DTOs et value objects nécessitaient 30 à 50 lignes de boilerplate (constructeur, getters, equals, hashCode, toString) pour zéro logique métier.

**Utilité concrète** : Remplacer les DTOs verbeux dans les APIs REST, les projections Spring Data, les value objects du domaine (montants, identifiants composites). Un Tech Lead impose les Records pour tout objet de transfert immuable.

**Exemple** :
```java
// Avant : ~40 lignes
// Après :
public record ClientDto(Long id, String nom, String ville) {}

// Usage
ClientDto dto = new ClientDto(1L, "Alice", "Paris");
System.out.println(dto.nom());  // accesseur sans "get"
```

**Constructeur compact** (validation) :
```java
public record ClientDto(Long id, String nom) {
    public ClientDto {  // compact constructor
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("nom obligatoire");
        }
    }
}
```

**Piège entretien** : Un Record est **final** et ses champs sont **final**. On ne peut pas l'étendre. Il ne remplace pas une entité JPA (qui a besoin d'un constructeur no-arg et de champs mutables pour Hibernate). En Spring Boot 3, les Records sont parfaits pour les DTOs et les réponses d'API, pas pour les entités.

**Réponse 30 s** : « Un Record est un porteur de données immuable qui élimine le boilerplate. On l'utilise pour les DTOs et value objects. Il ne faut pas l'utiliser pour les entités JPA ni quand on a besoin d'héritage ou de mutabilité. »

---

### 2. Sealed Classes (Java 17, finalisé)

**En une phrase** : Hiérarchie **fermée** : seules les classes explicitement listées peuvent étendre ou implémenter le type scellé.

**Problème résolu** : Impossible de garantir qu'une hiérarchie est complète. Un `switch` sur un type ouvert nécessite toujours un `default`, même si tous les cas métier sont couverts.

**Utilité concrète** : Modéliser des résultats fermés (succès/échec), des états métier (créé, validé, rejeté), des types d'événements. Combiné au pattern matching, le compilateur vérifie l'**exhaustivité**.

**Exemple** :
```java
sealed interface ResultatCredit permits Accordé, Refusé, EnAttente {}

record Accordé(String id, double montant) implements ResultatCredit {}
record Refusé(String raison) implements ResultatCredit {}
record EnAttente(String dossier) implements ResultatCredit {}

// Le compilateur sait que ces 3 cas sont les seuls
String traiter(ResultatCredit r) {
    return switch (r) {
        case Accordé a -> "OK: " + a.montant();
        case Refusé r2 -> "KO: " + r2.raison();
        case EnAttente e -> "En cours: " + e.dossier();
        // pas de default nécessaire
    };
}
```

**Règles** : Les sous-types doivent être `final`, `sealed` ou `non-sealed`. `non-sealed` ouvre à nouveau la hiérarchie.

**Piège entretien** : Sealed ne remplace pas l'héritage classique. C'est un outil de **modélisation de domaine** : quand vous savez que la liste des cas est fermée et ne doit pas être étendue par des tiers. Spring Boot 3 utilise peu Sealed dans son API publique, mais c'est très demandé en entretien Tech Lead pour montrer la maîtrise du langage.

**Réponse 30 s** : « Sealed permet de fermer une hiérarchie à une liste explicite de sous-types. Combiné au pattern matching switch, le compilateur garantit l'exhaustivité sans default. C'est un outil de domain modeling, pas un remplacement de l'héritage. »

---

### 3. Pattern Matching for instanceof (Java 16, finalisé)

**En une phrase** : Supprime le cast redondant après un `instanceof` en liant directement la variable typée.

**Problème résolu** : `if (obj instanceof Client) { Client c = (Client) obj; ... }` — le cast est redondant et source d'erreurs.

**Utilité concrète** : Tout code qui dispatche sur le type. Fréquent dans les handlers, les parsers, les mappers.

**Exemple** :
```java
// Avant
if (obj instanceof Client) {
    Client c = (Client) obj;
    return c.getNom();
}

// Après
if (obj instanceof Client c) {
    return c.getNom();
}
```

**Piège entretien** : Le pattern matching `instanceof` reste **impératif**. Pour un dispatch multi-cas, préférer `switch` avec pattern matching (Java 21, preview en 17).

**Réponse 30 s** : « Pattern matching instanceof élimine le cast redondant en liant la variable dans la condition. C'est du sucre syntaxique, pas un changement de sémantique. »

---

### 4. Switch Expressions (Java 14, finalisé)

**En une phrase** : `switch` qui **retourne une valeur**, avec syntaxe flèche et exhaustivité vérifiée.

**Problème résolu** : Le `switch` traditionnel nécessite `break`, peut tomber dans le fall-through, et ne retourne pas de valeur (oblige à déclarer une variable avant).

**Utilité concrète** : Remplacer les chaînes `if/else if` et les `switch` verbeux dans les services, les mappers, les factories.

**Exemple** :
```java
// Avant
String categorie;
switch (solde) {
    case 0: categorie = "vide"; break;
    case 1: categorie = "faible"; break;
    default: categorie = "ok";
}

// Après
String categorie = switch (solde) {
    case 0 -> "vide";
    case 1 -> "faible";
    default -> "ok";
};
```

**`yield`** pour les blocs multi-lignes :
```java
String cat = switch (solde) {
    case 0 -> "vide";
    default -> {
        String base = solde > 1000 ? "élevé" : "moyen";
        yield base;
    }
};
```

**Piège entretien** : Un `switch` expression **doit être exhaustif**. Avec un `enum` ou un type scellé, le compilateur vérifie. Avec un `int` ou `String`, un `default` est obligatoire.

**Réponse 30 s** : « Switch expression retourne une valeur, utilise la flèche pour éviter le fall-through, et exige l'exhaustivité. C'est la base du pattern matching switch de Java 21. »

---

### 5. Text Blocks (Java 15, finalisé)

**En une phrase** : Chaînes multi-lignes sans échappement, avec indentation gérée automatiquement.

**Problème résolu** : Les requêtes SQL ou JSON inline nécessitaient des `\n` et des `\"` illisibles.

**Utilité concrète** : Requêtes SQL natives dans Spring Data, payloads JSON de test, messages multi-lignes.

**Exemple** :
```java
String sql = """
    SELECT c.id, c.nom, c.solde
    FROM clients c
    WHERE c.solde > :seuil
    ORDER BY c.nom
    """;
```

**Piège entretien** : L'indentation est déterminée par la position de la `"""` fermante. Les espaces communs sont supprimés. Pas d'interpolation de variables en Java 17 (String Templates est preview en 21, pas finalisé).

**Réponse 30 s** : « Text Block est une chaîne multi-lignes littérale qui supprime l'indentation commune. On l'utilise pour le SQL et le JSON inline. Pas d'interpolation en Java 17. »

---

### 6. `var` (Java 10)

**En une phrase** : Inférence de type locale pour les variables.

**Problème résolu** : Les types génériques complexes étaient répétés à gauche et à droite : `Map<String, List<Client>> map = new HashMap<String, List<Client>>();`

**Utilité concrète** : Lisibilité locale quand le type est évident à droite. À éviter quand l'inférence cache le type réel.

**Exemple** :
```java
// Bon usage
var clients = new ArrayList<Client>();
var index = new HashMap<Long, Client>();

// Mauvais usage (type non évident)
var resultat = service.calculer();  // quel type ?
```

**Piège entretien** : `var` n'est **pas** du typage dynamique. Le type est inféré à la compilation et ne change jamais. Restrictions : pas de champ, pas de paramètre, pas de retour, doit être initialisé.

**Réponse 30 s** : « var est une inférence de type locale, pas du dynamique. On l'utilise quand le type est évident à droite. On l'évite quand il masque l'intention. »

---

### Synthèse Entretien — Java 17 en 5 phrases

1. **Records** : porteurs de données immuables, DTOs et value objects, pas d'entités JPA.
2. **Sealed** : hiérarchie fermée, combinée au switch pour l'exhaustivité, domain modeling.
3. **Pattern Matching instanceof** : élimine le cast redondant, base du switch pattern de Java 21.
4. **Switch Expressions** : retourne une valeur, exhaustif, remplace les chaînes if/else.
5. **Text Blocks** : SQL/JSON multi-lignes lisibles, indentation gérée, pas d'interpolation en 17.

---

**Prochain bloc au choix** : **Java 21** (Virtual Threads, Pattern Matching switch, Record Patterns, Sequenced Collections) ou **Spring Boot 3** (migration Jakarta, Security 6, breaking changes). Dis-moi lequel.