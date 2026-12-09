# MVC (Model–View–Controller)

## Définition
MVC est un patron d'architecture (Architectural Pattern) qui sépare une application en trois composants : Model, View et Controller.

## Composants

- **Model** : représente les données et les règles métier de l'application.
- **View** : présente les données à l'utilisateur (interface graphique ou réponse).
- **Controller** : reçoit les requêtes, coordonne les traitements et sélectionne la réponse.

## Flux de fonctionnement

1. L'utilisateur déclenche une action.
2. Le Controller reçoit la requête.
3. Le Controller sollicite le Model.
4. Le Model traite les données et retourne le résultat.
5. Le Controller transmet les données à la View.
6. La View présente le résultat.

## Principes fondamentaux

- **Séparation des responsabilités (SoC)** : chaque composant possède un rôle distinct.
- **Faible couplage** : les composants restent indépendants autant que possible.
- **Maintenabilité** : faciliter l'évolution et les tests de chaque composant.

## MVC avec Spring Boot

| Composant | Spring |
|---|---|
| Model | Entités, DTO, objets métier |
| View | JSON, HTML, templates |
| Controller | `@Controller`, `@RestController` |

## À retenir

MVC est un patron de conception architectural qui organise une application autour de trois responsabilités : présentation, traitement des requêtes et gestion des données.