# \# Agentic AI (IA Agentique)

# 

# \## 1. Définition

# 

# L'\*\*Agentic AI\*\* désigne des systèmes d'intelligence artificielle capables de poursuivre un objectif de manière relativement autonome en planifiant des actions, utilisant des outils, prenant des décisions et adaptant leur comportement selon les résultats obtenus.

# 

# Contrairement à un chatbot classique, un système agentique peut exécuter plusieurs étapes pour accomplir une tâche.

# 

# \## 2. Concepts fondamentaux

# 

# \- \*\*AI Agent\*\* : entité IA capable de raisonner, décider et agir pour atteindre un objectif.

# \- \*\*Goal\*\* : objectif à atteindre.

# \- \*\*LLM\*\* : modèle de langage utilisé pour comprendre et raisonner.

# \- \*\*Tools\*\* : fonctions ou services externes accessibles à l'agent.

# \- \*\*Memory\*\* : conservation du contexte et des informations utiles.

# \- \*\*Planning\*\* : décomposition d'un objectif en plusieurs tâches.

# \- \*\*Reasoning\*\* : analyse permettant de choisir les actions.

# \- \*\*Action\*\* : opération exécutée par l'agent.

# \- \*\*Observation\*\* : résultat retourné après une action.

# \- \*\*Feedback Loop\*\* : boucle permettant à l'agent d'ajuster ses actions selon les résultats.

# 

# \## 3. Fonctionnement d'un AI Agent

# 

# \### Agent Loop

# 

# 1\. \*\*Perception\*\* : réception de l'objectif et du contexte.

# 2\. \*\*Reasoning\*\* : analyse de la situation.

# 3\. \*\*Planning\*\* : définition des étapes à réaliser.

# 4\. \*\*Tool Selection\*\* : sélection des outils nécessaires.

# 5\. \*\*Action Execution\*\* : exécution des actions.

# 6\. \*\*Observation\*\* : analyse des résultats.

# 7\. \*\*Iteration\*\* : répétition du cycle jusqu'à atteindre l'objectif ou une condition d'arrêt.

# 

# \## 4. Architecture d'un AI Agent

# 

# Les principaux composants :

# 

# \- \*\*LLM\*\* : moteur de raisonnement.

# \- \*\*System Prompt\*\* : instructions et rôle de l'agent.

# \- \*\*Tools\*\* : API, fonctions, bases de données et services externes.

# \- \*\*Memory\*\* : mémoire conversationnelle ou persistante.

# \- \*\*Planner\*\* : planification des tâches.

# \- \*\*Executor\*\* : exécution des actions.

# \- \*\*Guardrails\*\* : règles de sécurité et de contrôle.

# \- \*\*Orchestrator\*\* : coordination des composants et des étapes.

# 

# \## 5. Types d'agents

# 

# \### 5.1. Single-Agent System

# 

# Un seul agent réalise l'ensemble des tâches en utilisant les outils disponibles.

# 

# \### 5.2. Multi-Agent System

# 

# Plusieurs agents spécialisés collaborent pour atteindre un objectif commun.

# 

# Concepts :

# \- \*\*Supervisor Agent\*\* : coordonne les agents et distribue les tâches.

# \- \*\*Worker Agent\*\* : exécute une tâche spécialisée.

# \- \*\*Handoff\*\* : transfert du contrôle entre agents.

# \- \*\*Agent Collaboration\*\* : coopération entre agents.

# \- \*\*Agent Communication\*\* : échange d'informations entre agents.

# \- \*\*Shared State\*\* : état partagé entre plusieurs agents.

# 

# \### 5.3. ReAct Agent

# 

# Approche combinant raisonnement et actions dans une boucle itérative.

# 

# \- Reasoning : réflexion sur la prochaine étape.

# \- Acting : exécution d'une action.

# \- Observation : analyse du résultat.

# 

# \### 5.4. Planning Agent

# 

# Agent capable de décomposer un objectif en sous-tâches et de planifier leur exécution.

# 

# \## 6. Orchestration et synchronisation Multi-Agent

# 

# L'orchestration permet de coordonner les agents, répartir les tâches et contrôler leurs interactions.

# 

# \### 6.1. Mécanismes d'orchestration

# 

# \- \*\*Supervisor Pattern\*\* : un agent central distribue les tâches et consolide les résultats.

# \- \*\*Sequential Execution\*\* : exécution successive des agents.

# \- \*\*Parallel Execution\*\* : exécution simultanée de plusieurs agents.

# \- \*\*Handoff\*\* : transfert du contrôle d'un agent vers un autre.

# \- \*\*Agent as a Tool\*\* : utilisation d'un agent spécialisé comme outil par un autre agent.

# \- \*\*Group Chat\*\* : conversation collective entre plusieurs agents.

# \- \*\*Shared State\*\* : partage d'un contexte et de résultats communs.

# 

# \### 6.2. Protocoles et communication

# 

# \- \*\*MCP (Model Context Protocol)\*\* : standardise la connexion des modèles IA aux outils et sources de données externes.

# \- \*\*A2A (Agent2Agent)\*\* : protocole facilitant la communication et la collaboration entre agents indépendants.

# \- \*\*API REST / gRPC\*\* : communication entre agents exposés comme services.

# \- \*\*Message Broker\*\* : communication asynchrone entre agents via des systèmes comme Kafka ou RabbitMQ.

# 

# \## 7. Outils et frameworks

# 

# \### 7.1. Frameworks de création et d'orchestration

# 

# \- \*\*LangChain\*\* : framework pour construire des applications LLM et des agents.

# \- \*\*LangGraph\*\* : orchestration d'agents sous forme de graphes, avec gestion d'état, workflows conditionnels et exécution parallèle.

# \- \*\*CrewAI\*\* : framework spécialisé dans les équipes d'agents autonomes et collaboratifs.

# \- \*\*Microsoft Agent Framework\*\* : framework Microsoft pour créer et orchestrer des agents et workflows multi-agents.

# \- \*\*AutoGen\*\* : ancien framework Microsoft orienté systèmes multi-agents.

# \- \*\*OpenAI Agents SDK\*\* : SDK pour créer des agents, utiliser des outils et déléguer des tâches entre agents.

# \- \*\*Semantic Kernel\*\* : SDK Microsoft pour intégrer des modèles IA, des fonctions et des agents.

# \- \*\*LlamaIndex\*\* : framework orienté données, RAG et agents IA.

# \- \*\*Spring AI\*\* : intégration de modèles IA, outils et agents dans l'écosystème Spring.

# 

# \### 7.2. Protocoles et standards

# 

# \- \*\*MCP\*\* : connexion standardisée aux outils et données.

# \- \*\*A2A\*\* : communication entre agents.

# \- \*\*Function Calling\*\* : mécanisme permettant à un LLM de demander l'exécution d'une fonction externe.

# 

# \## 8. Agentic AI vs Chatbot vs RAG

# 

# | Critère | Chatbot | RAG | Agentic AI |

# |---|---|---|---|

# | Objectif | Répondre | Répondre avec des sources externes | Atteindre un objectif |

# | Recherche documentaire | Optionnelle | Centrale | Possible |

# | Utilisation d'outils | Limitée | Principalement recherche | Multiple |

# | Planification | Non nécessaire | Non nécessaire | Oui |

# | Actions autonomes | Non | Non | Oui |

# | Itérations | Conversationnelles | Recherche + génération | Boucle décision/action |

# 

# \## 9. Sécurité et gouvernance

# 

# \- \*\*Human-in-the-Loop\*\* : validation humaine avant certaines actions.

# \- \*\*Permission Management\*\* : contrôle des autorisations des agents.

# \- \*\*Tool Security\*\* : sécurisation des outils accessibles.

# \- \*\*Guardrails\*\* : contrôle des entrées, sorties et actions.

# \- \*\*Audit Trail\*\* : traçabilité des décisions et exécutions.

# \- \*\*Observability\*\* : suivi des appels LLM, actions, erreurs et performances.

# \- \*\*Cost Management\*\* : maîtrise des coûts liés aux appels et à l'exécution.

# 

# \## 10. À retenir

# 

# L'Agentic AI transforme un LLM en système capable d'agir :

# 

# \- LLM : raisonnement et compréhension.

# \- Tools : interaction avec le monde extérieur.

# \- Memory : conservation du contexte.

# \- Planning : organisation des tâches.

# \- Orchestration : coordination des actions et des agents.

# \- Communication : échanges entre agents.

# \- Feedback Loop : adaptation selon les résultats.

# 

# \*\*Agentic AI = LLM + Tools + Memory + Planning + Autonomous Execution + Orchestration.\*\*

