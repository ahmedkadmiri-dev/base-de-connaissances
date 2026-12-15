# MapStruct

## Définition

**MapStruct** est une bibliothèque Java de mapping qui génère automatiquement du code de conversion entre objets (DTO, Entity, etc.) à la compilation.

Elle repose sur les annotations et le traitement des annotations (*Annotation Processing*), sans utiliser la réflexion à l'exécution.

## Architecture

| Composant | Responsabilité |
|---|---|
| Mapper | Conversion entre DTO et Entity |
| Transformer | Orchestration des transformations complexes |
| Utils | Méthodes statiques réutilisables |
| MapStruct | Génération automatique du code de mapping |

## Dépendances

```xml
<properties>
    <mapstruct.version>1.6.3</mapstruct.version>
</properties>

<dependencies>
    <dependency>
        <groupId>org.mapstruct</groupId>
        <artifactId>mapstruct</artifactId>
        <version>${mapstruct.version}</version>
    </dependency>
</dependencies>

<build>
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-compiler-plugin</artifactId>
            <configuration>
                <annotationProcessorPaths>
                    <path>
                        <groupId>org.mapstruct</groupId>
                        <artifactId>mapstruct-processor</artifactId>
                        <version>${mapstruct.version}</version>
                    </path>
                </annotationProcessorPaths>
            </configuration>
        </plugin>
    </plugins>
</build>
```

## Exemple d'implémentation

### 1. DTO

```java
public record ProspectDto(
        String nom,
        String prenom,
        String email
) {}
```

### 2. Entity

```java
@Entity
@Getter
@Setter
public class Prospect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String fullName;
}
```

### 3. Utils

Classe contenant des méthodes statiques réutilisables dans les mappings.

```java
public final class ProspectUtils {

    private ProspectUtils() {
    }

    @Named("toUpperCase")
    public static String toUpperCase(String value) {
        return value == null ? null : value.toUpperCase(Locale.ROOT);
    }

    public static String buildFullName(String nom, String prenom) {
        return Stream.of(nom, prenom)
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.joining(" "));
    }
}
```

### 4. Mapper

Mapping DTO vers Entity avec appel des méthodes Utils.

```java
@Mapper(
    componentModel = "spring",
    uses = ProspectUtils.class
)
public interface ProspectMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "nom", qualifiedByName = "toUpperCase")
    @Mapping(target = "prenom", qualifiedByName = "toUpperCase")
    @Mapping(
        target = "fullName",
        expression = "java(ProspectUtils.buildFullName(dto.nom(), dto.prenom()))"
    )
    Prospect toEntity(ProspectDto dto);
}
```

### 5. Transformer

Composant Spring responsable de l'orchestration des transformations.

```java
@Component
@RequiredArgsConstructor
public class ProspectTransformer {

    private final ProspectMapper prospectMapper;

    public Prospect transform(ProspectDto dto) {
        return prospectMapper.toEntity(dto);
    }
}
```

## Bonnes pratiques

- **Mapper** : centraliser les conversions entre objets.
- **Transformer** : gérer les transformations complexes et leur orchestration.
- **Utils** : regrouper les méthodes statiques génériques et réutilisables.
- **MapStruct** : privilégier `@Mapping` et `qualifiedByName` pour les transformations déclaratives.
- Éviter les expressions Java complexes dans les annotations.
- Ne pas placer de règles métier dans les classes Utils.
