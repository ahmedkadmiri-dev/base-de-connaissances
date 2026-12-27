# \# Jira

# 

# \## Définition

# 

# Outil de gestion du travail permettant de planifier, suivre

# et organiser les activités d'une équipe.

# 

# \## Types de tickets

# 

# | Type | Définition |

# |---|---|

# | Epic | Regroupement de plusieurs besoins importants. |

# | Story | Besoin apportant une valeur utilisateur. |

# | Task | Travail à réaliser. |

# | Bug | Anomalie à corriger. |

# | Sub-task | Sous-tâche rattachée à un ticket parent. |

# 

# Les types de tickets sont configurables selon le projet.

# 

# \## Champs essentiels

# 

# \- Summary : titre du ticket.

# \- Description : contexte et besoin.

# \- Assignee : responsable du traitement.

# \- Reporter : auteur du ticket.

# \- Priority : niveau de priorité.

# \- Status : état du ticket.

# \- Story Points : estimation relative.

# \- Sprint : itération associée.

# \- Labels : étiquettes de classification.

# \- Components : regroupement par domaine technique.

# \- Fix Version : version cible de livraison.

# 

# \## Workflow

# 

# Ensemble des statuts et transitions du cycle de vie

# d'un ticket.

# 

# \- Status : état du ticket.

# \- Transition : passage entre deux statuts.

# \- Condition : règle autorisant une transition.

# \- Validator : contrôle des données avant transition.

# \- Post function : action exécutée après transition.

# 

# \## Board

# 

# \- Scrum Board : suivi du travail par Sprint.

# \- Kanban Board : suivi du flux continu.

# \- Column : représentation d'une étape du workflow.

# \- Swimlane : regroupement visuel des tickets.

# \- WIP Limit : limitation du travail en cours.

# 

# \## Backlog et Sprint

# 

# \- Backlog : liste ordonnée des éléments à traiter.

# \- Sprint : période de travail de durée fixe.

# \- Active Sprint : Sprint en cours.

# \- Sprint Goal : objectif du Sprint.

# 

# \## Relations entre tickets

# 

# \- Blocks / Is blocked by : dépendance bloquante.

# \- Relates to : association entre tickets.

# \- Duplicates : duplication d'un ticket.

# \- Parent / Child : relation hiérarchique.

# 

# \## JQL

# 

# Jira Query Language permet de rechercher et filtrer

# les tickets selon des critères.

# 

# \### Opérateurs

# 

# \- `=` / `!=` : égalité / différence.

# \- `IN` / `NOT IN` : appartenance / exclusion.

# \- `\~` : recherche textuelle.

# \- `IS EMPTY` : champ vide.

# \- `AND` / `OR` : combinaison de conditions.

# \- `ORDER BY` : tri des résultats.

# 

# \### Fonctions essentielles

# 

# \- `currentUser()` : utilisateur connecté.

# \- `openSprints()` : Sprints actifs.

# \- `futureSprints()` : Sprints futurs.

# \- `startOfDay()` : début de la journée.

# 

# \## Dashboards et rapports

# 

# \- Dashboard : tableau de bord personnalisable.

# \- Filter : recherche JQL enregistrée.

# \- Gadget : composant de visualisation.

# \- Burndown Chart : travail restant dans le Sprint.

# \- Velocity Chart : travail terminé par Sprint.

# \- Cumulative Flow Diagram : répartition du travail

# &#x20; par statut dans le temps.

# 

# \## Automation

# 

# Automatisation des actions selon des règles :

# 

# \- Trigger : événement déclencheur.

# \- Condition : critère d'exécution.

# \- Action : opération à effectuer.

