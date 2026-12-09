Voici la version compacte, théorique et sans exemples, en conservant les notions essentielles.

# Programmation orientée objet (POO)

## 1. Définition

La programmation orientée objet (POO) est un paradigme qui organise le logiciel autour d'objets regroupant un état (attributs) et des comportements (méthodes).

## 2. Concepts fondamentaux

| Concept          | Définition                                                                                      |
| ---------------- | ----------------------------------------------------------------------------------------------- |
| Classe           | Modèle définissant la structure et le comportement des objets.                                  |
| Objet            | Instance d'une classe possédant un état et des comportements.                                   |
| Attribut         | Donnée représentant une caractéristique d'un objet.                                             |
| Méthode          | Opération définissant le comportement d'un objet.                                               |
| Constructeur     | Mécanisme d'initialisation d'un objet.                                                          |
| Interface        | Contrat définissant des comportements à implémenter.                                            |
| Classe abstraite | Classe non instanciable pouvant contenir des attributs et des méthodes abstraites ou concrètes. |

## 3. Les quatre piliers de la POO

| Principe      | Définition                                                                            |
| ------------- | ------------------------------------------------------------------------------------- |
| Encapsulation | Protection de l'état interne et contrôle de son accès.                                |
| Héritage      | Transmission et spécialisation des caractéristiques d'une classe.                     |
| Polymorphisme | Capacité à manipuler différents types d'objets à travers une même abstraction.        |
| Abstraction   | Exposition des fonctionnalités essentielles en masquant les détails d'implémentation. |

### 3.1. Abstraction et implémentation

- **Abstraction :** définit ce qui doit être fait.
- **Implémentation :** définit comment cela est réalisé.
- **Interface :** définit un contrat.
- **Classe abstraite :** définit un contrat et peut fournir des comportements communs.

## 4. Les formes de polymorphisme

| Forme                                  | Définition                                                                                            |
| -------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| Surcharge (Overloading)                | Plusieurs méthodes de même nom avec des signatures différentes. Résolution statique à la compilation. |
| Redéfinition (Overriding)              | Spécialisation d'une méthode héritée. Résolution dynamique à l'exécution.                             |
| Sous-typage (Subtype Polymorphism)     | Manipulation de différents types à travers un type parent commun.                                     |
| Paramétrique (Parametric Polymorphism) | Abstraction sur les types à l'aide des génériques.                                                    |

## 5. Relations entre objets

| Relation    | Définition                                                  |
| ----------- | ----------------------------------------------------------- |
| Association | Relation structurelle entre objets indépendants.            |
| Agrégation  | Relation HAS-A faible, avec des cycles de vie indépendants. |
| Composition | Relation HAS-A forte, avec dépendance du cycle de vie.      |
| Héritage    | Relation de spécialisation IS-A.                            |
| Dépendance  | Relation d'utilisation ponctuelle d'un autre objet.         |

## 6. Composition et héritage

- **Héritage (IS-A) :** spécialisation d'un type existant.
- **Composition (HAS-A) :** assemblage d'objets collaborant entre eux.

Privilégier la composition lorsque l'héritage n'est pas justifié par une véritable relation de spécialisation.

## 7. Bonnes pratiques

- Respecter l'encapsulation.
- Privilégier la composition lorsque pertinente.
- Programmer contre des abstractions.
- Favoriser la cohésion et limiter le couplage.
- Éviter les hiérarchies d'héritage profondes.
- Favoriser l'immuabilité lorsque pertinente.
- Garantir la cohérence de l'état des objets.

## 8. Avantages et limites

| Avantages       | Limites                         |
| --------------- | ------------------------------- |
| Modularité      | Risque de sur-ingénierie        |
| Réutilisabilité | Complexité des hiérarchies      |
| Maintenabilité  | Multiplication des abstractions |
| Extensibilité   | Coût de conception              |
| Encapsulation   | Risque de couplage excessif     |

Ajouter un exemple Java minimalIllustrer les relations par des exemples