# Machine Learning & Deep Learning

## 1. Machine Learning (ML)

### Définition

Le **Machine Learning** (apprentissage automatique) est une branche de l'intelligence artificielle permettant à un système d'apprendre à partir de données afin de réaliser des prédictions, classifications ou prises de décision, sans programmer explicitement chaque règle métier.

### Concepts fondamentaux

- **Dataset** : ensemble de données utilisé pour entraîner et évaluer un modèle.
- **Feature** : caractéristique ou variable d'entrée du modèle.
- **Label / Target** : valeur que le modèle cherche à prédire.
- **Training** : phase d'apprentissage du modèle à partir des données.
- **Model** : représentation mathématique apprise à partir des données.
- **Prediction / Inference** : utilisation du modèle entraîné pour produire un résultat.
- **Training set** : données utilisées pour entraîner le modèle.
- **Test set** : données utilisées pour évaluer sa capacité de généralisation.
- **Overfitting** : modèle trop adapté aux données d'entraînement, peu performant sur de nouvelles données.
- **Underfitting** : modèle trop simple pour apprendre correctement les relations dans les données.
- **Accuracy** : proportion de prédictions correctes.
- **Generalization** : capacité du modèle à fonctionner sur des données jamais rencontrées.

## 2. Les grandes familles du Machine Learning

### 2.1. Supervised Learning (apprentissage supervisé)

Apprentissage à partir de données étiquetées : chaque entrée possède un résultat attendu.

Deux grandes catégories :

#### A. Regression (régression)

Prédire une valeur numérique continue.

Principaux algorithmes :

- **Linear Regression** : modélise une relation linéaire entre les variables d'entrée et une valeur numérique.
- **Multiple Linear Regression** : régression linéaire utilisant plusieurs variables explicatives.
- **Polynomial Regression** : modélise des relations non linéaires à l'aide de termes polynomiaux.
- **Ridge Regression** : régression linéaire avec régularisation L2 pour limiter le surapprentissage.
- **Lasso Regression** : régression avec régularisation L1 permettant notamment de réduire certaines variables à zéro.
- **Decision Tree Regression** : utilise un arbre de décisions pour prédire une valeur numérique.
- **Random Forest Regression** : combine plusieurs arbres de décision pour améliorer la robustesse des prédictions.

#### B. Classification

Prédire une catégorie ou une classe.

Principaux algorithmes :

- **Logistic Regression** : estime la probabilité d'appartenance à une classe.
- **Decision Tree** : utilise une succession de règles pour attribuer une classe.
- **Random Forest** : combine plusieurs arbres de décision pour classifier.
- **SVM (Support Vector Machine)** : cherche une frontière optimale séparant les différentes classes.
- **KNN (K-Nearest Neighbors)** : classe un élément selon les classes de ses K voisins les plus proches.
- **Naive Bayes** : algorithme probabiliste basé sur le théorème de Bayes et une hypothèse d'indépendance conditionnelle.
- **Gradient Boosting** : combine progressivement plusieurs modèles faibles pour améliorer les prédictions.
- **XGBoost** : implémentation optimisée du Gradient Boosting.

### 2.2. Unsupervised Learning (apprentissage non supervisé)

Apprentissage à partir de données non étiquetées. Le modèle cherche automatiquement des structures ou des relations dans les données.

Principales approches :

#### A. Clustering (regroupement)

Regrouper des données similaires dans des groupes appelés clusters.

- **K-Means** : regroupe les données autour de K centres de clusters.
- **DBSCAN** : identifie des groupes selon la densité des données et détecte les points isolés.
- **Hierarchical Clustering** : construit une hiérarchie de groupes de données.

#### B. Dimensionality Reduction (réduction de dimensionnalité)

Réduire le nombre de variables tout en conservant les informations importantes.

- **PCA (Principal Component Analysis)** : réduit les dimensions en conservant les principales variations des données.
- **t-SNE** : technique de réduction de dimension utilisée notamment pour visualiser des données complexes.
- **Autoencoders** : réseaux de neurones capables d'apprendre une représentation compacte des données.

#### C. Association Rules

Identifier des relations et des associations fréquentes entre des éléments.

- **Apriori** : identifie des ensembles d'éléments fréquemment associés.
- **FP-Growth** : recherche des associations fréquentes de manière optimisée.

### 2.3. Reinforcement Learning (apprentissage par renforcement)

Apprentissage dans lequel un agent interagit avec un environnement et améliore son comportement en fonction des récompenses ou pénalités reçues.

Concepts fondamentaux :

- **Agent** : entité qui prend des décisions.
- **Environment** : environnement dans lequel l'agent évolue.
- **Action** : décision prise par l'agent.
- **State** : état actuel de l'environnement.
- **Reward** : récompense ou pénalité associée à une action.
- **Policy** : stratégie utilisée par l'agent pour choisir ses actions.

Principaux algorithmes :
- **Q-Learning** : apprend la valeur des actions dans différents états.
- **Deep Q-Network (DQN)** : combine Q-Learning et réseaux de neurones.
- **Policy Gradient** : optimise directement la stratégie de décision.

## 3. Deep Learning (DL)

### Définition

Le **Deep Learning** est une sous-catégorie du Machine Learning basée sur des réseaux de neurones artificiels composés de plusieurs couches, capables d'apprendre automatiquement des représentations complexes à partir de grandes quantités de données.

### Concepts fondamentaux

- **Neural Network** : réseau de neurones artificiels organisé en couches.
- **Neuron** : unité de calcul qui reçoit des entrées et produit une sortie.
- **Input Layer** : couche recevant les données.
- **Hidden Layers** : couches réalisant les transformations et apprentissages.
- **Output Layer** : couche produisant le résultat.
- **Weights** : paramètres appris pendant l'entraînement.
- **Bias** : paramètre permettant d'ajuster le calcul d'un neurone.
- **Activation Function** : fonction introduisant de la non-linéarité dans le réseau.
- **Backpropagation** : mécanisme de calcul des gradients permettant d'ajuster les poids.
- **Epoch** : passage complet sur les données d'entraînement.
- **Batch** : sous-ensemble de données traité pendant une étape d'entraînement.
- **Learning Rate** : paramètre contrôlant l'ampleur des ajustements des poids.

## 4. Les grandes architectures de Deep Learning

### 4.1. ANN (Artificial Neural Network)

Réseau de neurones artificiels généraliste composé de couches de neurones connectées entre elles.

Utilisation : classification et régression sur des données structurées.

### 4.2. CNN (Convolutional Neural Network)

Réseau de neurones spécialisé dans l'analyse des données spatiales, notamment les images. Il détecte automatiquement des caractéristiques visuelles à travers des convolutions.

Utilisation : reconnaissance d'images, détection d'objets et vision par ordinateur.

### 4.3. RNN (Recurrent Neural Network)

Réseau de neurones conçu pour traiter des séquences de données en conservant une information issue des éléments précédents.

Utilisation : séries temporelles, traitement de séquences et analyse de texte.

Variantes :
- **LSTM** : améliore la mémorisation des dépendances à long terme.
- **GRU** : variante simplifiée du LSTM.

### 4.4. Transformer

Architecture basée sur le mécanisme d'**Attention**, permettant de traiter les relations entre les éléments d'une séquence sans dépendre d'un traitement strictement séquentiel.

Utilisation : traitement du langage naturel, traduction, génération de texte, analyse de documents et IA générative.

Concepts associés :
- **Attention** : identifie les éléments importants dans une séquence.
- **Self-Attention** : permet à chaque élément d'une séquence de prendre en compte les autres éléments.
- **Embedding** : représentation numérique d'un élément (mot, token, etc.).
- **Encoder** : transforme les données d'entrée en représentations contextualisées.
- **Decoder** : génère une sortie à partir des représentations disponibles.
- **LLM (Large Language Model)** : grand modèle de langage généralement basé sur une architecture Transformer.

## 5. Machine Learning vs Deep Learning

| Critère | Machine Learning | Deep Learning |
|---|---|---|
| Approche | Algorithmes d'apprentissage | Réseaux de neurones profonds |
| Données | Structurées ou non | Souvent volumineuses |
| Features | Souvent définies manuellement | Apprises automatiquement |
| Ressources | Généralement modérées | Souvent importantes |
| Interprétabilité | Souvent plus accessible | Généralement plus difficile |
| Exemples | Regression, SVM, KNN | CNN, RNN, Transformer |

## 6. Synthèse : classification des approches

- **Machine Learning**
  - Supervised Learning
    - Regression
    - Classification
  - Unsupervised Learning
    - Clustering
    - Dimensionality Reduction
    - Association Rules
  - Reinforcement Learning

- **Deep Learning**
  - ANN
  - CNN
  - RNN
    - LSTM
    - GRU
  - Transformer
    - LLM

**À retenir :** le Machine Learning regroupe les méthodes d'apprentissage automatique. Le Deep Learning en constitue une sous-famille fondée sur les réseaux de neurones profonds. Les Transformers constituent aujourd'hui une architecture majeure de l'IA générative.