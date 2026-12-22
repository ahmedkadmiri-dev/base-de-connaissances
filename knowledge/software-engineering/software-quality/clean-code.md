# Best Practices

## Définition

Les **Best Practices** regroupent les pratiques recommandées pour développer, tester, sécuriser et maintenir des applications de manière cohérente et fiable.

## 1. Organisation du code

- Respecter les conventions du langage et du framework.
- Organiser les packages par domaine ou responsabilité.
- Séparer les couches de présentation, métier et accès aux données.
- Centraliser les configurations et constantes partagées.
- Éviter les dépendances inutiles entre modules.
- Utiliser des DTO pour les échanges entre couches ou avec les API lorsque nécessaire.

## 2. Gestion des données

- Valider les données aux frontières de l'application.
- Utiliser des types adaptés aux données métier.
- Éviter les conversions implicites risquées.
- Utiliser les transactions pour garantir la cohérence des opérations.
- Éviter les accès répétitifs et inutiles à la base de données.
- Définir clairement les règles de pagination et de tri.

## 3. Gestion des API

- Respecter les conventions HTTP et REST.
- Utiliser les codes de statut HTTP appropriés.
- Versionner les API lorsque nécessaire.
- Uniformiser les formats de réponse et d'erreur.
- Valider les entrées et contrôler les sorties.
- Documenter les contrats avec OpenAPI.

## 4. Gestion des dépendances

- Utiliser des versions maîtrisées et compatibles.
- Éviter les dépendances redondantes.
- Préférer les bibliothèques reconnues et maintenues.
- Surveiller les vulnérabilités des dépendances.
- Centraliser la gestion des versions.
- Éviter les dépendances circulaires entre modules.

## 5. Tests

- Écrire des tests unitaires pour les règles métier.
- Tester les interactions entre composants avec des tests d'intégration.
- Couvrir les cas nominaux, limites et erreurs.
- Isoler les dépendances externes lorsque nécessaire.
- Éviter les tests dépendants de leur ordre d'exécution.
- Maintenir des tests déterministes et reproductibles.

## 6. Sécurité

- Appliquer le principe du moindre privilège.
- Ne jamais exposer les secrets dans le code source.
- Valider et assainir les entrées utilisateur.
- Contrôler les autorisations côté serveur.
- Utiliser des mécanismes d'authentification éprouvés.
- Maintenir les dépendances à jour.
- Protéger les données sensibles dans les logs.

## 7. Logs et observabilité

- Utiliser des niveaux de logs adaptés : ERROR, WARN, INFO, DEBUG, TRACE.
- Privilégier les logs structurés.
- Ajouter des identifiants de corrélation aux échanges distribués.
- Éviter les informations sensibles dans les logs.
- Journaliser les événements métier et techniques importants.
- Ne pas utiliser les logs comme mécanisme de gestion des erreurs.

## 8. Git et collaboration

- Utiliser des commits atomiques et explicites.
- Respecter une convention de nommage des branches.
- Éviter de committer les fichiers générés et secrets.
- Effectuer des Pull Requests avant les fusions.
- Associer les changements aux tickets correspondants.
- Maintenir un historique Git compréhensible.

## 9. Performance

- Mesurer avant d'optimiser.
- Éviter les traitements et requêtes inutiles.
- Utiliser la pagination pour les grandes collections.
- Maîtriser les accès concurrents aux ressources partagées.
- Adapter les mécanismes de cache aux besoins métier.
- Surveiller la consommation mémoire et CPU.

## 10. Principes de conception associés

S'appuyer sur les principes et patterns définis dans `software-design`, sans les redéfinir :

- SOLID.
- Design Patterns.
- DRY, KISS et YAGNI.
- Composition over Inheritance.
- Separation of Concerns.
- Principle of Least Knowledge.
- Principle of Least Astonishment.