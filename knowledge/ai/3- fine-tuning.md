# \# Fine-Tuning (LLM)

# 

# \## 1. Définition

# 

# Le \*\*Fine-Tuning\*\* est une technique consistant à adapter un modèle préentraîné (\*Pretrained Model\*) à un domaine, une tâche ou un comportement spécifique en poursuivant son entraînement sur un dataset spécialisé.

# 

# Contrairement au RAG, le Fine-Tuning modifie les paramètres du modèle.

# 

# \## 2. Les principales méthodes

# 

# \### 2.1. Full Fine-Tuning

# 

# Modification de l'ensemble des paramètres du modèle à partir de données spécialisées.

# 

# \- Adaptation approfondie du modèle.

# \- Consommation importante de ressources GPU.

# \- Coût d'entraînement élevé.

# 

# \### 2.2. PEFT (Parameter-Efficient Fine-Tuning)

# 

# Méthodes permettant d'adapter un modèle en modifiant uniquement une partie limitée de ses paramètres.

# 

# \- \*\*LoRA (Low-Rank Adaptation)\*\* : ajoute des matrices de faible rang pour adapter le modèle sans modifier directement tous ses paramètres.

# \- \*\*QLoRA (Quantized LoRA)\*\* : combine quantification du modèle et LoRA pour réduire la consommation mémoire.

# \- \*\*Adapters\*\* : ajoute de petits modules entraînables dans le réseau.

# \- \*\*Prefix Tuning\*\* : apprend des vecteurs de préfixe ajoutés au contexte du modèle.

# \- \*\*Prompt Tuning\*\* : apprend des embeddings de prompt optimisés.

# 

# \### 2.3. Instruction Fine-Tuning

# 

# Adaptation d'un modèle sur des exemples d'instructions et de réponses afin d'améliorer sa capacité à suivre des consignes.

# 

# \### 2.4. Domain-Specific Fine-Tuning

# 

# Adaptation d'un modèle à un domaine métier spécifique à partir de données spécialisées.

# 

# \### 2.5. Preference Fine-Tuning

# 

# Adaptation du comportement du modèle à partir de préférences humaines ou de comparaisons entre réponses.

# 

# \- \*\*RLHF (Reinforcement Learning from Human Feedback)\*\* : utilise les retours humains pour améliorer le comportement du modèle.

# \- \*\*DPO (Direct Preference Optimization)\*\* : optimise directement le modèle à partir de préférences entre réponses, sans pipeline RLHF classique.

# 

# \## 3. Pipeline Fine-Tuning

# 

# 1\. \*\*Base Model Selection\*\* : sélection du modèle préentraîné.

# 2\. \*\*Dataset Preparation\*\* : constitution du dataset spécialisé.

# 3\. \*\*Data Cleaning\*\* : nettoyage et validation des données.

# 4\. \*\*Data Formatting\*\* : préparation des exemples au format attendu par le modèle.

# 5\. \*\*Training Configuration\*\* : définition des hyperparamètres et de la méthode d'entraînement.

# 6\. \*\*Fine-Tuning\*\* : adaptation du modèle.

# 7\. \*\*Evaluation\*\* : mesure des performances du modèle adapté.

# 8\. \*\*Model Deployment\*\* : mise à disposition du modèle.

# 

# \## 4. Outils et frameworks

# 

# \### 4.1. Frameworks d'entraînement

# 

# \- \*\*Hugging Face Transformers\*\* : chargement, entraînement et adaptation des modèles.

# \- \*\*Hugging Face PEFT\*\* : implémentation des méthodes LoRA, QLoRA et autres techniques PEFT.

# \- \*\*TRL (Transformer Reinforcement Learning)\*\* : outils pour SFT, DPO et méthodes d'optimisation par préférences.

# \- \*\*Axolotl\*\* : framework simplifiant le Fine-Tuning des LLM.

# \- \*\*Unsloth\*\* : optimisation de l'entraînement et du Fine-Tuning des modèles.

# \- \*\*DeepSpeed\*\* : optimisation de l'entraînement distribué des grands modèles.

# 

# \### 4.2. Plateformes cloud

# 

# \- \*\*Hugging Face AutoTrain\*\* : plateforme d'entraînement de modèles.

# \- \*\*AWS SageMaker\*\* : entraînement et déploiement de modèles ML.

# \- \*\*Google Vertex AI\*\* : plateforme cloud pour entraîner et adapter des modèles.

# \- \*\*Azure AI Foundry\*\* : plateforme Microsoft pour personnaliser et déployer des modèles IA.

# 

# \### 4.3. Modèles de base

# 

# \- \*\*Llama\*\* : modèles de langage de Meta.

# \- \*\*Mistral\*\* : modèles de langage de Mistral AI.

# \- \*\*Qwen\*\* : famille de modèles de langage d'Alibaba.

# \- \*\*Gemma\*\* : famille de modèles de Google.

# \- \*\*DeepSeek\*\* : famille de modèles IA de DeepSeek.

# 

# \## 5. RAG vs Fine-Tuning

# 

# | Critère | RAG | Fine-Tuning |

# |---|---|---|

# | Objectif | Enrichir les connaissances | Adapter le comportement |

# | Mécanisme | Recherche documentaire | Entraînement supplémentaire |

# | Paramètres du modèle | Inchangés | Modifiés |

# | Actualisation | Mise à jour des documents | Nouvel entraînement |

# | Infrastructure | Index et moteur de recherche | Ressources d'entraînement |

# 

# \*\*À retenir :\*\* RAG apporte des connaissances externes au modèle au moment de l'inférence. Fine-Tuning adapte les paramètres du modèle à une tâche ou un comportement spécifique.

