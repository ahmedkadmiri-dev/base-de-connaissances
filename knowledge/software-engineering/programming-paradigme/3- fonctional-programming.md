# Programmation fonctionnelle (Functional Programming)

## 1. Définition

La programmation fonctionnelle est un paradigme qui construit les traitements à partir de fonctions, en privilégiant l'immutabilité, la composition et la limitation des effets de bord.

## 2. Principes fondamentaux

| Principe | Définition |
|---|---|
| Fonction pure | Fonction produisant le même résultat pour les mêmes entrées, sans effet de bord. |
| Immutabilité | État qui ne peut pas être modifié après sa création. |
| Effets de bord | Modifications de l'état externe ou interactions avec l'environnement. |
| Fonctions de première classe | Fonctions pouvant être affectées, transmises et retournées. |
| Fonctions d'ordre supérieur | Fonctions acceptant ou retournant d'autres fonctions. |
| Composition | Combinaison de fonctions simples pour construire des traitements complexes. |
| Déclarativité | Description du résultat attendu plutôt que des étapes d'exécution. |

## 3. Implémentation en Java

Java est un langage multiparadigme. Depuis Java 8, plusieurs fonctionnalités permettent d'adopter la programmation fonctionnelle.

| Notion | API / Fonctionnalité Java | Rôle |
|---|---|---|
| Expressions lambda | Lambda Expressions | Définir des comportements sous forme de fonctions. |
| Interfaces fonctionnelles | `@FunctionalInterface` | Définir des contrats à méthode abstraite unique. |
| Prédicats | `Predicate<T>` | Tester une condition. |
| Fonctions | `Function<T, R>` | Transformer une valeur. |
| Consommateurs | `Consumer<T>` | Exécuter un traitement sans retour. |
| Fournisseurs | `Supplier<T>` | Fournir une valeur sans paramètre. |
| Fonctions binaires | `BiFunction<T, U, R>` | Transformer deux entrées en un résultat. |
| Opérateurs unaires | `UnaryOperator<T>` | Transformer une valeur en une valeur du même type. |
| Opérateurs binaires | `BinaryOperator<T>` | Combiner deux valeurs du même type. |
| Références de méthodes | Method References | Référencer directement une méthode existante. |
| Traitement de données | Stream API | Filtrer, transformer et agréger des séquences de données. |
| Flux parallèles | Parallel Streams | Exécuter des traitements de flux en parallèle. |
| Gestion des valeurs absentes | `Optional<T>` | Représenter explicitement une valeur potentiellement absente. |
| Agrégation | `Collectors` | Collecter et regrouper les résultats des flux. |
| Composition | `compose()`, `andThen()` | Combiner des fonctions. |
| Immutabilité | `record`, `List.of()`, `Set.of()`, `Map.of()` | Favoriser des données non modifiables. |

## 4. À retenir

Java est un langage multiparadigme qui permet de combiner programmation impérative, orientée objet et fonctionnelle. Il ne garantit pas la pureté fonctionnelle, mais fournit les mécanismes nécessaires pour adopter ce paradigme.