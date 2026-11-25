# Design Principles

Principes de conception visant à améliorer la lisibilité, la maintenabilité, la réutilisabilité et l'évolutivité du code.

| Principe | Description |
|---|---|
| **DRY (Don't Repeat Yourself)** | Éviter la duplication des règles métier et centraliser les connaissances communes. |
| **KISS (Keep It Simple, Stupid)** | Privilégier les solutions simples et compréhensibles plutôt que les implémentations complexes. |
| **YAGNI (You Aren't Gonna Need It)** | Ne pas développer des fonctionnalités ou abstractions qui ne répondent pas à un besoin actuel. |
| **Composition over Inheritance** | Privilégier la composition d'objets plutôt que l'héritage pour favoriser la flexibilité et limiter le couplage. |
| **Separation of Concerns (SoC)** | Séparer les responsabilités métier et techniques dans des composants distincts. |
| **High Cohesion / Low Coupling** | Favoriser des composants fortement cohésifs et faiblement couplés entre eux. |
| **Principle of Least Knowledge (Law of Demeter)** | Un objet doit communiquer principalement avec ses collaborateurs directs, sans connaître les détails internes d'autres objets. |
| **Fail Fast** | Détecter et signaler rapidement les erreurs pour éviter la propagation d'états invalides. |
| **Principle of Least Astonishment** | Concevoir des API et des comportements prévisibles, conformes aux attentes des développeurs. |