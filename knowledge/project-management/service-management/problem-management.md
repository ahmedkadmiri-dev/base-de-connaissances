# \# Problem Management

# 

# \## Définition

# 

# Processus visant à identifier les causes racines des incidents, prévenir leur réapparition et réduire leur impact sur les services informatiques.

# 

# \## Objectifs

# 

# \- Identifier les causes racines des incidents.

# \- Éviter la récurrence des incidents.

# \- Réduire les interruptions de service.

# \- Mettre en place des actions correctives et préventives.

# 

# \## Concepts essentiels

# 

# \- Problem : cause réelle ou potentielle d'un ou plusieurs incidents.

# \- Root Cause : cause fondamentale à l'origine du problème.

# \- RCA (Root Cause Analysis) : analyse des causes racines.

# \- Known Error : problème dont la cause est identifiée mais pas nécessairement résolue.

# \- Workaround : solution temporaire permettant de contourner le problème.

# \- Corrective Action : action visant à éliminer la cause identifiée.

# \- Preventive Action : action visant à éviter l'apparition ou la réapparition du problème.

# \- KEDB (Known Error Database) : base documentaire des erreurs connues et de leurs contournements.

# 

# \## Déclencheurs

# 

# \- Incidents récurrents.

# \- Incident majeur en production.

# \- Anomalies présentant un risque de réapparition.

# \- Alertes révélant une défaillance potentielle.

# \- Analyse des tendances des incidents.

# 

# \## Techniques d'analyse

# 

# \- 5 Whys : recherche progressive de la cause racine par questionnement.

# \- Fishbone Diagram (Ishikawa) : classification des causes possibles.

# \- Fault Tree Analysis : analyse des combinaisons de défaillances.

# \- Log Analysis : analyse des journaux applicatifs et techniques.

# 

# \## Cycle de gestion

# 

# 1\. Identification : détecter et enregistrer le problème.

# 2\. Classification : catégoriser et évaluer son impact.

# 3\. Investigation : analyser les symptômes et collecter les preuves.

# 4\. RCA : identifier la ou les causes racines.

# 5\. Workaround : définir un contournement si nécessaire.

# 6\. Resolution : mettre en œuvre une correction durable.

# 7\. Validation : vérifier l'efficacité de la correction.

# 8\. Closure : documenter les résultats et clôturer le problème.

# 

# \## Responsabilités

# 

# \- Problem Manager : coordonner le processus de gestion des problèmes.

# \- Tech Lead : piloter l'analyse technique et les corrections applicatives.

# \- Développeurs : investiguer et corriger les défauts.

# \- Équipe Ops : analyser l'infrastructure, les déploiements et les environnements.

# \- Incident Manager : fournir les informations relatives aux incidents associés.

# 

# \## Indicateurs

# 

# \- Problem Volume : nombre de problèmes identifiés.

# \- Recurring Incident Rate : taux d'incidents récurrents.

# \- RCA Completion Rate : taux de problèmes ayant une analyse des causes racines terminée.

# \- Known Errors : nombre d'erreurs connues non résolues.

# \- Problem Resolution Time : délai moyen de résolution des problèmes.

# 

# \## Incident vs Problem

# 

# | Incident Management | Problem Management |

# |---|---|

# | Rétablir rapidement le service. | Identifier les causes racines. |

# | Traiter les symptômes et l'impact immédiat. | Traiter les causes sous-jacentes. |

# | Privilégier la rapidité de rétablissement. | Prévenir la réapparition. |

# | Peut utiliser un workaround. | Recherche une correction durable. |

# 

# \## Bonnes pratiques

# 

# \- Associer les problèmes aux incidents concernés.

# \- Prioriser les problèmes selon leur impact et leur risque.

# \- Documenter les analyses RCA.

# \- Suivre les actions correctives jusqu'à leur validation.

# \- Capitaliser les erreurs connues et les workarounds.

# \- Vérifier l'absence de récurrence après correction.

