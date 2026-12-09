# Programmation impérative et déclarative

## 1. Programmation impérative (Imperative Programming)

Paradigme qui décrit **comment** réaliser un traitement en définissant explicitement les instructions et leur ordre d'exécution.

**Concepts fondamentaux :**
- Instructions : opérations exécutées séquentiellement.
- Variables : stockage et modification de l'état.
- Affectations : modification des valeurs.
- Conditions : contrôle du flux d'exécution.
- Boucles : répétition des traitements.
- Effets de bord : modification de l'état ou interactions externes.

## 2. Programmation déclarative (Declarative Programming)

Paradigme qui décrit **quoi** obtenir sans détailler explicitement toutes les étapes nécessaires à l'exécution.

**Concepts fondamentaux :**
- Expression du résultat attendu.
- Abstraction des mécanismes d'exécution.
- Composition des opérations.
- Immutabilité : limitation des modifications d'état.
- Déclarativité : séparation entre intention et exécution.

## 3. Comparaison

| Critère | Impérative | Déclarative |
|---|---|---|
| Approche | Comment faire ? | Quoi obtenir ? |
| Contrôle | Explicite | Abstrait |
| État | Souvent mutable | Favorise l'immutabilité |
| Instructions | Séquentielles | Opérations composées |
| Maintenance | Dépend des étapes | Dépend de l'intention exprimée |
| Exécution | Contrôlée par le développeur | Déléguée à l'abstraction utilisée |

## 4. Implémentation en Java

**Objectif :** récupérer les noms des utilisateurs actifs.

### 4.1. Approche impérative — boucle `forEach`

```java
List<String> activeNames = new ArrayList<>();

users.forEach(user -> {
    if (user.isActive()) {
        activeNames.add(user.getName());
    }
});
```

Le développeur contrôle les étapes, la condition et la modification de la collection résultat.

### 4.2. Approche déclarative — Stream API

```java
List<String> activeNames = users.stream()
    .filter(User::isActive)
    .map(User::getName)
    .toList();
```

Le développeur décrit les transformations souhaitées sans gérer explicitement les étapes de parcours et de construction du résultat.

## 5. Synthèse

| Paradigme | Notions Java associées |
|---|---|
| Impératif | Variables, affectations, conditions, boucles (`for`, `while`, `forEach` avec mutations). |
| Déclaratif | Stream API, expressions lambda, références de méthodes, Optional, Collectors. |

**À retenir :** l'impératif décrit les étapes d'exécution (*How*), tandis que le déclaratif exprime le résultat attendu (*What*). Java permet de combiner les deux approches dans une même application.