# \# Clean Architecture

# 

# \## Définition

# Architecture qui consiste à organiser une application en couches concentriques, en plaçant les règles métier au centre et en isolant les détails techniques à l'extérieur.

# 

# \## Couches principales

# 

# \- \*\*Entities (Domain)\*\* : règles métier fondamentales et objets métier.

# \- \*\*Use Cases (Application)\*\* : logique applicative et orchestration des opérations métier.

# \- \*\*Interface Adapters\*\* : adaptation des données entre les cas d'utilisation et les systèmes externes (Controllers, Presenters, Gateways).

# \- \*\*Frameworks \& Drivers (Infrastructure)\*\* : technologies et mécanismes externes (Spring, JPA, REST, Database).

# 

# \## Principes fondamentaux

# 

# \- \*\*Dependency Rule\*\* : les dépendances pointent toujours vers l'intérieur.

# \- \*\*Dependency Inversion\*\* : les couches internes ne dépendent pas des détails techniques.

# \- \*\*Separation of Concerns\*\* : chaque couche possède une responsabilité distincte.

# \- \*\*Framework Independence\*\* : le métier reste indépendant des frameworks.

# \- \*\*Testability\*\* : les règles métier sont testables indépendamment de l'infrastructure.

# 

# \## Flux de dépendances

# 

# `Frameworks \& Drivers → Interface Adapters → Use Cases → Entities`

# 

# \## À retenir

# La Clean Architecture protège le cœur métier des dépendances techniques. Les frameworks, bases de données et interfaces sont des détails remplaçables.

