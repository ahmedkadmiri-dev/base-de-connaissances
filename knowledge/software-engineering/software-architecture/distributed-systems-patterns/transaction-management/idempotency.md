# Idempotency Pattern

## Définition
Pattern garantissant qu'une même opération peut être exécutée plusieurs fois sans reproduire ses effets métier. Il permet de sécuriser les retries et d'éviter les doublons dans les systèmes distribués.

## Principe
- Identifier chaque opération par une clé unique (`Idempotency-Key`).
- Vérifier si la clé a déjà été traitée.
- Si elle existe, retourner le résultat précédent.
- Sinon, exécuter l'opération et enregistrer son résultat.

## Exemple

```http
POST /simulations
Idempotency-Key: simulation-001
```

- Premier appel : création de la simulation.
- Appel répété avec la même clé : retour du résultat existant, sans nouvelle création.

## Implémentation
- **Database** : table `IDEMPOTENCY_RECORD` avec contrainte d'unicité.
- **Redis** : stockage temporaire des clés et résultats.
- **Spring Boot** : filtre ou service dédié à la gestion de l'idempotence.

## À retenir
Idempotency Pattern = même opération répétée → un seul effet métier.