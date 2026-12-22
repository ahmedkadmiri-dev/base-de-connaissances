\# Code Smells



\## Définition



Un \*\*Code Smell\*\* est un indicateur d'un problème potentiel de conception ou d'implémentation qui peut nuire à la lisibilité, à la maintenabilité, à l'évolutivité ou à la testabilité du code.



\## 1. Bloaters



Éléments devenus excessivement volumineux ou complexes.



\- \*\*Long Method\*\* : méthode trop longue.

\- \*\*Large Class\*\* : classe ayant trop de responsabilités.

\- \*\*Long Parameter List\*\* : méthode avec trop de paramètres.

\- \*\*Primitive Obsession\*\* : utilisation excessive de types primitifs au lieu de types métier.

\- \*\*Data Clumps\*\* : groupes de données qui apparaissent régulièrement ensemble.



\## 2. Object-Orientation Abusers



Mauvaise utilisation des principes de la programmation orientée objet.



\- \*\*Switch Statements\*\* : logique conditionnelle répétée basée sur un même type.

\- \*\*Temporary Field\*\* : attribut utilisé uniquement dans certaines situations.

\- \*\*Refused Bequest\*\* : sous-classe qui n'utilise pas ou rejette les comportements hérités.

\- \*\*Alternative Classes with Different Interfaces\*\* : classes réalisant des fonctions similaires avec des interfaces différentes.



\## 3. Change Preventers



Structures qui rendent les modifications coûteuses et dispersées.



\- \*\*Divergent Change\*\* : une classe doit être modifiée pour plusieurs raisons différentes.

\- \*\*Shotgun Surgery\*\* : une modification nécessite des changements dans plusieurs classes.

\- \*\*Parallel Inheritance Hierarchies\*\* : chaque création de sous-classe dans une hiérarchie impose une création dans une autre.



\## 4. Dispensables



Éléments inutiles, redondants ou pouvant être supprimés.



\- \*\*Duplicate Code\*\* : duplication de code.

\- \*\*Dead Code\*\* : code inutilisé.

\- \*\*Lazy Class\*\* : classe qui n'apporte pas suffisamment de valeur.

\- \*\*Speculative Generality\*\* : abstraction créée pour un besoin hypothétique.

\- \*\*Data Class\*\* : classe contenant principalement des données sans comportement métier.



\## 5. Couplers



Couplage excessif entre classes ou composants.



\- \*\*Feature Envy\*\* : méthode qui utilise davantage les données d'une autre classe que celles de sa propre classe.

\- \*\*Inappropriate Intimacy\*\* : classes trop dépendantes des détails internes l'une de l'autre.

\- \*\*Message Chains\*\* : enchaînement excessif d'appels entre objets.

\- \*\*Middle Man\*\* : classe qui délègue presque tout à une autre classe.

\- \*\*Incomplete Library Class\*\* : bibliothèque qui ne fournit pas toutes les fonctionnalités nécessaires.

