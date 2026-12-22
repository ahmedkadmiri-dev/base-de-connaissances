# Code Review

## Définition

La **Code Review** est un processus de vérification du code réalisé par un ou plusieurs développeurs afin de valider sa conformité aux exigences fonctionnelles, techniques et architecturales avant son intégration.

## 1. Objectifs

- Vérifier la correction fonctionnelle.
- Garantir le respect des conventions de développement.
- Vérifier la cohérence avec l'architecture existante.
- Identifier les problèmes de sécurité.
- Améliorer la lisibilité et la compréhension du code.
- Partager les connaissances entre développeurs.
- Réduire les risques liés aux changements.

## 2. Types de Code Review

- **Over-the-Shoulder Review** : revue directe entre développeurs.
- **Pair Programming** : développement à deux avec vérification continue.
- **Pull Request Review** : vérification du code avant fusion dans une branche.
- **Formal Code Inspection** : revue structurée suivant un processus formel.

## 3. Points de contrôle

- **Functional Correctness** : conformité aux règles métier.
- **Architecture** : respect des responsabilités et des dépendances.
- **Security** : validation des contrôles d'accès et des entrées.
- **Error Handling** : gestion des erreurs et exceptions.
- **API Contracts** : cohérence des interfaces et contrats d'échange.
- **Database** : cohérence des transactions et accès aux données.
- **Performance** : absence de traitements inutilement coûteux.
- **Tests** : pertinence des scénarios et cas limites.
- **Documentation** : mise à jour des informations techniques nécessaires.

## 4. Workflow Pull Request

1. Création de la Pull Request.
2. Analyse automatique du code.
3. Vérification par les reviewers.
4. Publication des commentaires.
5. Correction des remarques.
6. Nouvelle validation.
7. Approbation et fusion.

## 5. Bonnes pratiques

- Garder des Pull Requests de taille raisonnable.
- Formuler des commentaires précis et constructifs.
- Distinguer les blocages des suggestions.
- Éviter les remarques subjectives.
- Vérifier le contexte métier avant de proposer une modification.
- Ne pas approuver un changement non compris.