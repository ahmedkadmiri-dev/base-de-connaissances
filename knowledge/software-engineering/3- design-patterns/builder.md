# Design Pattern Builder

## Définition

Le **Builder Pattern** est un patron de conception créationnel (*Creational Design Pattern*) qui permet de construire un objet progressivement, propriété par propriété.

Il permet d'éviter les constructeurs avec de nombreux paramètres et de rendre l'instanciation plus lisible.

## Avec Lombok (@Builder)

Lombok génère automatiquement le Builder à la compilation.

```java
@Getter
@Builder
public class User {

    private String firstName;
    private String lastName;
    private String email;
    private Integer age;
}
```

### Utilisation

```java
User user = User.builder()
        .firstName("Ahmed")
        .lastName("Kadmiri")
        .email("ahmed@email.com")
        .age(30)
        .build();
```

- `builder()` : initialise le Builder.
- Les méthodes `firstName()`, `email()`... définissent les propriétés.
- `build()` : construit et retourne l'objet.

## Valeurs par défaut

Utiliser `@Builder.Default` pour conserver une valeur initialisée lorsque la propriété n'est pas renseignée dans le Builder.

```java
@Getter
@Builder
public class User {

    private String name;

    @Builder.Default
    private boolean active = true;
}
```

## Utilisation avec Spring Boot

Utile pour construire des DTO, des réponses API et des objets métier.

```java
return UserResponse.builder()
        .id(user.getId())
        .firstName(user.getFirstName())
        .email(user.getEmail())
        .build();
```

## À retenir

- `@Builder` est une annotation Lombok, pas Spring.
- Le Builder est généré à la compilation.
- Il facilite la création d'objets avec plusieurs propriétés.
- Il permet de renseigner uniquement les propriétés nécessaires.
- Il ne nécessite pas l'injection Spring.
- Dépendance : `org.projectlombok:lombok`.