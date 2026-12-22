# Refactoring

## Définition

Le **Refactoring** consiste à modifier la structure interne du code sans changer son comportement fonctionnel, afin d'améliorer sa qualité, sa lisibilité et sa maintenabilité.

## 1. Techniques de refactoring

### Méthodes et fonctions

- **Extract Method** : extraire un bloc de code dans une méthode dédiée.
- **Inline Method** : remplacer un appel par le contenu de la méthode.
- **Extract Variable** : extraire une expression dans une variable explicite.
- **Replace Magic Number with Constant** : remplacer une valeur arbitraire par une constante nommée.
- **Rename Method / Variable** : donner un nom plus explicite.

### Classes et responsabilités

- **Extract Class** : extraire une partie des responsabilités dans une nouvelle classe.
- **Move Method** : déplacer une méthode vers la classe la plus appropriée.
- **Move Field** : déplacer un attribut vers une autre classe.
- **Inline Class** : fusionner une classe peu utile dans une autre.
- **Replace Inheritance with Composition** : remplacer l'héritage par la composition.

### Paramètres et données

- **Introduce Parameter Object** : regrouper plusieurs paramètres dans un objet.
- **Preserve Whole Object** : transmettre un objet plutôt que plusieurs de ses attributs.
- **Replace Parameter with Method** : remplacer un paramètre calculable par un appel de méthode.
- **Encapsulate Field** : protéger l'accès direct à un attribut.
- **Replace Primitive with Object** : remplacer un type primitif par un type métier.

### Conditions et logique

- **Replace Conditional with Polymorphism** : remplacer des conditions répétitives par du polymorphisme.
- **Decompose Conditional** : extraire les conditions complexes dans des méthodes explicites.
- **Consolidate Conditional Expression** : regrouper des conditions ayant le même résultat.
- **Remove Control Flag** : supprimer les variables utilisées uniquement pour contrôler le flux.
- **Replace Nested Conditional with Guard Clauses** : remplacer les conditions imbriquées par des clauses de garde.

### Simplification

- **Remove Dead Code** : supprimer le code inutilisé.
- **Remove Duplicate Code** : éliminer les duplications.
- **Simplify Method** : réduire la complexité d'une méthode.
- **Separate Query from Modifier** : séparer les méthodes de lecture et de modification.
- **Encapsulate Collection** : contrôler les modifications d'une collection.

## 2. Principes à respecter

- Préserver le comportement fonctionnel.
- Effectuer des modifications progressives.
- S'appuyer sur des tests automatisés.
- Éviter les abstractions inutiles.
- Privilégier une forte cohésion et un faible couplage.
- Limiter les changements à un objectif précis.

## 3. Démarche de refactoring

1. Identifier le problème de conception.
2. Vérifier la couverture des tests.
3. Choisir une technique adaptée.
4. Effectuer une petite modification.
5. Exécuter les tests.
6. Vérifier que le comportement fonctionnel est préservé.
7. Répéter jusqu'à obtenir la structure souhaitée.