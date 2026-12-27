# Change Management

## Définition

Processus visant à évaluer, autoriser et contrôler les changements apportés aux services informatiques afin de limiter les risques et les interruptions.

Dans ITIL 4, cette pratique est appelée Change Enablement.

## Objectifs

- Réduire les risques liés aux changements.
- Limiter les interruptions de service.
- Garantir la traçabilité des modifications.
- Coordonner les interventions.
- Sécuriser les mises en production.

## Concepts essentiels

- Change : modification pouvant avoir un impact sur un service.
- RFC (Request for Change) : demande formelle de changement.
- Change Record : enregistrement et suivi du changement.
- Impact Assessment : évaluation des conséquences.
- Risk Assessment : évaluation des risques.
- CAB (Change Advisory Board) : instance consultative d'évaluation des changements.
- Change Authority : autorité responsable de l'autorisation.
- Change Window : période autorisée pour réaliser le changement.
- Backout Plan : procédure de retour à l'état précédent.

## Types de changements

- Standard Change : changement préautorisé, à faible risque et répétitif.
- Normal Change : changement nécessitant une évaluation et une autorisation.
- Emergency Change : changement urgent nécessitant un processus accéléré.

## Cycle de gestion

1. Request : création de la demande de changement.
2. Assessment : analyse de l'impact et des risques.
3. Authorization : approbation par l'autorité compétente.
4. Planning : planification de l'intervention.
5. Implementation : réalisation du changement.
6. Validation : vérification du résultat.
7. Closure : clôture et documentation.

## Éléments à vérifier avant autorisation

- Justification et périmètre du changement.
- Impact métier et technique.
- Risques et dépendances.
- Plan de déploiement.
- Plan de retour arrière (Rollback / Backout Plan).
- Tests et validations.
- Fenêtre de changement.
- Communication aux parties prenantes.

## CAB (Change Advisory Board)

Instance consultative pouvant réunir :

- Change Manager.
- Responsables techniques.
- Responsable métier.
- Responsable exploitation.
- Experts concernés.

Le CAB conseille sur les risques et les conditions du changement. L'autorité de décision dépend du modèle de gouvernance.

## Indicateurs

- Change Success Rate : proportion de changements réussis.
- Change Failure Rate : proportion de changements entraînant un échec.
- Emergency Change Rate : proportion de changements urgents.
- Unauthorized Changes : nombre de changements non autorisés.
- Change Lead Time : délai entre la demande et la réalisation du changement.

## Change vs Release vs Deployment

- Change Management : encadre et autorise les modifications.
- Release Management : organise la mise à disposition d'une version.
- Deployment : installe une version dans un environnement.