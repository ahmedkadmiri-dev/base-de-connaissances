# Engineering Standards – Java 21 / Spring Boot 3

## Objectif

Définir un ensemble de conventions et de bonnes pratiques communes pour garantir :

- La qualité et la lisibilité du code.
- La maintenabilité et l'évolutivité des applications.
- La réduction de la dette technique.
- La réutilisabilité des composants.
- La facilité des tests et des revues de code.
- La cohérence des développements au sein de l'équipe.

---

# 1. Clean Code & Design Principles

### Méthodes et responsabilités

- Privilégier les méthodes courtes, explicites et à responsabilité unique.
- Extraire les traitements complexes dans des méthodes privées.
- Éviter les méthodes longues comportant plusieurs niveaux d'imbrication.
- Appliquer le principe SRP : une classe doit avoir une responsabilité clairement définie.
- Utiliser les retours anticipés (*Early Return*) pour limiter les conditions imbriquées.
- Éviter les méthodes avec plus de 3 paramètres lorsque cela nuit à la lisibilité.
- Regrouper les paramètres cohérents dans un objet adapté.

### Factorisation et réutilisabilité

- Éviter la duplication de code (DRY).
- Conserver les méthodes auxiliaires spécifiques dans leur classe d'origine.
- Extraire les traitements partagés dans des composants dédiés.
- Réserver les classes Utils aux méthodes génériques, stateless et sans dépendances.
- Éviter les classes Helper et Utils fourre-tout.
- Ne pas introduire d'abstraction sans besoin réel (YAGNI).

### Principes de conception

- SOLID : respecter les principes de conception orientée objet.
- KISS : privilégier les solutions simples.
- DRY : éviter la duplication.
- YAGNI : ne pas anticiper les besoins non exprimés.
- Separation of Concerns : séparer les responsabilités.
- High Cohesion : regrouper les fonctionnalités liées.
- Loose Coupling : limiter les dépendances entre composants.

---

# 2. Java 21 – Modern Java

### DTO et Records

- Privilégier les `record` pour les DTO d'API (Request / Response).
- Utiliser les records pour les objets de données immuables.
- Éviter les DTO mutables lorsqu'aucune mutation n'est nécessaire.
- Utiliser Bean Validation sur les composants des records.
- Conserver les classes classiques lorsque l'héritage, la mutabilité ou un cycle de vie particulier est nécessaire.

```java
public record ProspectRequest(
        @NotBlank String nom,
        @NotBlank String prenom,
        @Email String email
) {}
```

### Streams API

- Privilégier les Streams pour les transformations déclaratives de collections.
- Utiliser `map()` pour transformer les éléments.
- Utiliser `filter()` pour filtrer les éléments.
- Utiliser `flatMap()` pour aplatir des structures imbriquées.
- Utiliser `collect()` ou les méthodes de terminaison adaptées pour produire un résultat.
- Éviter les effets de bord dans les opérations intermédiaires.
- Ne pas remplacer systématiquement les boucles `for` par des Streams : choisir la solution la plus lisible.
- Éviter les Streams excessivement complexes ou chaînés.

```java
// À éviter pour une simple transformation
List<String> noms = new ArrayList<>();

prospects.forEach(prospect ->
        noms.add(prospect.getNom())
);

// Préférer une approche déclarative
List<String> noms = prospects.stream()
        .map(Prospect::getNom)
        .toList();
```

### Optional

- Utiliser `Optional` pour exprimer l'absence potentielle d'une valeur de retour.
- Privilégier `orElseThrow()` pour les valeurs obligatoires.
- Utiliser `map()` et `flatMap()` pour les transformations adaptées.
- Éviter `Optional.get()` sans vérification.
- Éviter `Optional` comme attribut d'Entity, DTO ou paramètre de méthode.

```java
Prospect prospect = prospectRepository.findById(id)
        .orElseThrow(() -> new ProspectNotFoundException(id));
```

### Lambdas et interfaces fonctionnelles

- Privilégier les références de méthodes lorsque cela améliore la lisibilité.
- Utiliser les interfaces fonctionnelles standard (`Function`, `Predicate`, `Consumer`, `Supplier`).
- Éviter les lambdas complexes contenant plusieurs responsabilités.
- Extraire les traitements complexes dans des méthodes nommées.

### Immutabilité

- Privilégier les variables `final` lorsque leur réaffectation est inutile.
- Favoriser les objets immuables.
- Éviter les mutations inutiles des collections.
- Utiliser `List.of()`, `Set.of()` et `Map.of()` pour les collections immuables lorsque pertinent.

### Gestion des chaînes

- Utiliser `StringUtils` ou les méthodes standard adaptées pour les contrôles de chaînes.
- Gérer explicitement les valeurs nulles.
- Utiliser `String.strip()` pour supprimer les espaces Unicode en début et fin de chaîne.
- Utiliser `String.isBlank()` pour contrôler les chaînes vides ou composées d'espaces.
- Éviter les concaténations répétitives dans les boucles.

---

# 3. Spring Boot – Best Practices

### Injection de dépendances

- Privilégier l'injection par constructeur.
- Utiliser `@RequiredArgsConstructor` lorsque pertinent.
- Éviter l'injection par attribut avec `@Autowired`.
- Déclarer les dépendances en `final` lorsqu'elles sont obligatoires.

### Architecture en couches

Respecter la séparation des responsabilités :

- Controller : exposition des API et gestion des requêtes HTTP.
- Service : orchestration et logique métier.
- Repository : accès aux données.
- Mapper : conversion entre DTO et Entity.
- Transformer : transformations complexes et orchestration dédiée.
- Utils : fonctions génériques sans état.

Éviter de placer la logique métier dans les Controllers et les Repositories.

### DTO et Entity

- Ne jamais exposer directement les Entities JPA dans les API.
- Séparer les Request DTO des Response DTO.
- Privilégier MapStruct pour les conversions DTO / Entity.
- Ne pas mélanger les règles métier avec le mapping technique.
- Utiliser des DTO adaptés aux besoins de chaque API plutôt que des objets génériques surchargés.

### Transactions

- Définir les frontières transactionnelles au niveau du Service.
- Utiliser `@Transactional` uniquement lorsque nécessaire.
- Privilégier les transactions courtes.
- Maîtriser les propagations (`REQUIRED`, `REQUIRES_NEW`, etc.).
- Éviter les appels réseau externes dans une transaction longue.
- Comprendre les limites des appels internes entre méthodes Spring en matière de proxy transactionnel.

### Gestion des exceptions

- Définir des exceptions métier explicites.
- Centraliser la gestion des exceptions API avec `@RestControllerAdvice`.
- Ne jamais masquer silencieusement une exception.
- Ne pas utiliser les exceptions pour le contrôle normal du flux.
- Préserver la cause initiale lors de l'encapsulation d'une exception.

### Configuration

- Externaliser les paramètres techniques.
- Utiliser `@ConfigurationProperties` pour les configurations structurées.
- Séparer les configurations par environnement.
- Ne jamais coder en dur les URLs, identifiants ou secrets.
- Utiliser les variables d'environnement ou un gestionnaire de secrets.

---

# 4. API REST – Standards

- Respecter les conventions REST.
- Utiliser les méthodes HTTP selon leur sémantique (`GET`, `POST`, `PUT`, `PATCH`, `DELETE`).
- Retourner les codes HTTP appropriés.
- Utiliser `ResponseEntity` lorsque le contrôle de la réponse HTTP est nécessaire.
- Retourner `204 No Content` lorsqu'aucun contenu n'est à retourner.
- Valider les entrées avec Bean Validation (`@Valid`, `@NotNull`, `@NotBlank`, etc.).
- Versionner les API lorsque nécessaire.
- Documenter les endpoints avec OpenAPI / Swagger.
- Ne jamais exposer les détails internes des exceptions aux consommateurs.
- Utiliser une structure d'erreur cohérente entre les API.

---

# 5. Persistence – JPA / Hibernate

- Éviter les requêtes N+1.
- Privilégier les projections lorsque toutes les colonnes d'une Entity ne sont pas nécessaires.
- Utiliser la pagination pour les volumes importants.
- Éviter les chargements inutiles des relations.
- Maîtriser les stratégies `LAZY` et `EAGER`.
- Éviter les relations bidirectionnelles sans nécessité.
- Utiliser les transactions pour garantir la cohérence des opérations.
- Éviter les traitements massifs en mémoire.
- Contrôler les requêtes SQL générées par Hibernate.
- Préférer les requêtes explicites lorsque leur comportement doit être maîtrisé.

---

# 6. Gestion des constantes et du nommage

### Nommage

| Élément | Convention |
|---|---|
| Classe | PascalCase |
| Interface | PascalCase |
| Méthode | camelCase |
| Variable | camelCase |
| Constante | SCREAMING_SNAKE_CASE |
| Package | lowercase |
| Enum | PascalCase |
| Valeur Enum | SCREAMING_SNAKE_CASE |

### Constantes

- Déclarer les constantes avec `private static final`.
- Éviter les Magic Numbers et Magic Strings.
- Regrouper les constantes partagées par domaine.
- Éviter les classes globales `Constants`.
- Privilégier les enums pour les ensembles fermés de valeurs métier.

```java
private static final int MAX_RETRY = 3;
private static final String DEFAULT_STATUS = "INITIALISEE";
```

---

# 7. Qualité et tests

### Tests unitaires

- Tester les comportements métier et les cas limites.
- Respecter le pattern Arrange / Act / Assert.
- Utiliser JUnit 5 et Mockito.
- Utiliser `@MockitoBean` pour les tests Spring concernés.
- Éviter les tests dépendants de l'ordre d'exécution.
- Éviter de tester les détails d'implémentation plutôt que le comportement.
- Nommer explicitement les tests selon le comportement attendu.

### Tests d'intégration

- Tester les interactions entre les couches.
- Vérifier les accès à la base de données.
- Tester les transactions et les contraintes.
- Utiliser Testcontainers ou une base de test adaptée lorsque pertinent.
- Ne pas substituer systématiquement les tests d'intégration par des mocks.

### Couverture

- Mesurer la couverture avec JaCoCo.
- Privilégier la couverture des chemins métier critiques.
- Ne pas rechercher un pourcentage de couverture au détriment de la pertinence des tests.

---

# 8. Maintenabilité et qualité logicielle

- Appliquer les règles de formatage automatiquement.
- Utiliser Spotless pour homogénéiser le code.
- Utiliser SonarQube pour détecter les problèmes de qualité.
- Supprimer les imports et variables inutilisés.
- Éviter les commentaires redondants.
- Documenter les décisions techniques non évidentes.
- Éviter les TODO sans suivi.
- Limiter la complexité cyclomatique.
- Supprimer le code mort.
- Refactoriser progressivement la dette technique.

---

# 9. Code Review – Exigences d'équipe

Chaque Pull Request doit vérifier :

- [ ] Respect des responsabilités et de l'architecture.
- [ ] Lisibilité et simplicité du code.
- [ ] Absence de duplication inutile.
- [ ] Respect des conventions de nommage.
- [ ] Gestion des valeurs nulles et des exceptions.
- [ ] Absence de régression fonctionnelle.
- [ ] Tests unitaires et d'intégration pertinents.
- [ ] Absence de problème majeur SonarQube.
- [ ] Absence de secrets ou de configurations sensibles.
- [ ] Documentation des changements lorsque nécessaire.

---

# 10. Principes directeurs du Tech Lead

1. La lisibilité prime sur l'astuce technique.
2. La simplicité prime sur la sur-ingénierie.
3. Une abstraction doit répondre à un besoin réel.
4. Une méthode doit exprimer clairement son intention.
5. Une classe doit avoir une responsabilité cohérente.
6. Une API doit exposer un contrat stable et maîtrisé.
7. Un test doit protéger un comportement fonctionnel.
8. Une optimisation doit être justifiée par un besoin ou une mesure.
9. Une dette technique doit être identifiée et suivie.
10. Toute évolution doit préserver la cohérence architecturale.

**Objectif final : construire des applications robustes, testables, évolutives et maintenables, tout en maintenant un niveau de qualité homogène au sein de l'équipe.**