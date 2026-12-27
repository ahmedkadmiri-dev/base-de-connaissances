# Release Management

## Définition

Processus de préparation, de coordination et de validation de la mise à disposition d'une version d'un produit ou d'un service.

## Objectifs

- Sécuriser les mises en production.
- Coordonner les équipes et les composants.
- Maîtriser les risques de livraison.
- Assurer la traçabilité des versions.

## Composants

- Release : ensemble des changements regroupés dans une version.
- Release Scope : périmètre fonctionnel et technique.
- Release Plan : calendrier et étapes de livraison.
- Release Candidate : version candidate à la validation.
- Release Notes : description des changements livrés.
- Deployment Plan : procédure de déploiement.
- Rollback Plan : procédure de retour à la version précédente.
- Go/No-Go : décision d'autoriser ou de reporter la mise en production.

## Types de Release

- Major : évolution majeure pouvant introduire des incompatibilités.
- Minor : ajout de fonctionnalités rétrocompatibles.
- Patch : corrections rétrocompatibles.

Ces types suivent Semantic Versioning lorsqu'il est adopté.

## Cycle de Release

### 1. Préparation

- Définir le périmètre et la version cible.
- Identifier les dépendances et les risques.
- Planifier la fenêtre de déploiement.
- Préparer les Release Notes.
- Préparer les plans de déploiement et de repli.

### 2. Validation

- Vérifier les tests et les critères de qualité.
- Valider la recette fonctionnelle.
- Vérifier les configurations et migrations.
- Valider le plan de rollback.
- Obtenir les approbations requises.

### 3. Décision Go/No-Go

- Vérifier les prérequis de production.
- Évaluer les risques résiduels.
- Confirmer la disponibilité des équipes.
- Autoriser ou reporter la release.

### 4. Déploiement

- Déployer les artefacts validés.
- Appliquer les configurations et migrations prévues.
- Vérifier l'état des composants.
- Exécuter les contrôles post-déploiement.

### 5. Post-déploiement

- Exécuter les Smoke Tests.
- Surveiller les métriques et les erreurs.
- Confirmer la stabilité du service.
- Déclencher le repli si nécessaire.
- Clôturer et documenter la release.

## Stratégies de Déploiement

- Recreate : remplacer l'ancienne version par la nouvelle.
- Rolling : remplacer progressivement les instances.
- Blue-Green : basculer le trafic entre deux environnements.
- Canary : exposer progressivement la nouvelle version à une partie du trafic.

## Stratégies de Repli (Fallback Strategies)

- Rollback : revenir à la version précédente.
- Roll-forward : déployer un correctif pour résoudre le problème.
- Blue-Green Switchback : rediriger le trafic vers l'environnement précédent.
- Feature Toggle : désactiver une fonctionnalité défectueuse sans redéployer.

## Préparation du Repli

- Définir les conditions de déclenchement.
- Identifier la stratégie de repli adaptée.
- Vérifier la compatibilité des versions.
- Prévoir la sauvegarde et la restauration des données.
- Définir les responsabilités et les délais de rétablissement.
- Tester le plan de repli avant la mise en production.

## Indicateurs

- Release Success Rate : proportion de releases réussies.
- Deployment Frequency : fréquence des déploiements.
- Change Failure Rate : proportion de déploiements entraînant un échec.
- Failed Deployment Recovery Time : délai de rétablissement après un déploiement défaillant.

## Release vs Deployment vs Change

- Release Management : organise la mise à disposition d'une version.
- Deployment : installe une version dans un environnement.
- Change Management : évalue et encadre les changements.