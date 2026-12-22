# \# RAG (Retrieval-Augmented Generation)

# 

# \## 1. Définition

# 

# Le \*\*RAG (Retrieval-Augmented Generation)\*\* est une architecture qui combine un système de recherche documentaire (\*Retrieval\*) avec un modèle de langage (\*LLM\*) afin de générer des réponses basées sur des informations externes.

# 

# Il permet d'enrichir les connaissances d'un LLM sans devoir réentraîner le modèle.

# 

# \## 2. Pipeline RAG

# 

# Le pipeline RAG se compose de deux phases principales.

# 

# \### 2.1. Indexation (Ingestion Pipeline)

# 

# Préparation et stockage des documents pour permettre leur recherche ultérieure.

# 

# 1\. \*\*Document Loading\*\* : récupération des documents (PDF, DOCX, TXT, HTML, etc.).

# 2\. \*\*Document Parsing\*\* : extraction du contenu textuel.

# 3\. \*\*Chunking\*\* : découpage des documents en fragments de texte.

# 4\. \*\*Embedding\*\* : transformation des fragments en vecteurs numériques.

# 5\. \*\*Indexing\*\* : stockage des vecteurs et métadonnées dans une base vectorielle.

# 

# \### 2.2. Recherche et génération (Retrieval Pipeline)

# 

# Traitement d'une question utilisateur et génération d'une réponse contextualisée.

# 

# 1\. \*\*User Query\*\* : réception de la question.

# 2\. \*\*Query Embedding\*\* : transformation de la question en vecteur.

# 3\. \*\*Retrieval\*\* : recherche des fragments pertinents dans la base vectorielle.

# 4\. \*\*Reranking\*\* : réorganisation des résultats selon leur pertinence.

# 5\. \*\*Context Augmentation\*\* : ajout des fragments sélectionnés au contexte du prompt.

# 6\. \*\*Generation\*\* : transmission du prompt enrichi au LLM.

# 7\. \*\*Response\*\* : génération de la réponse à l'utilisateur.

# 

# \## 3. Architecture simplifiée

# 

# ```text

# &#x20;         INDEXATION

# &#x20;             |

# &#x20;     Documents sources

# &#x20;             |

# &#x20;      Document Parsing

# &#x20;             |

# &#x20;          Chunking

# &#x20;             |

# &#x20;         Embedding

# &#x20;             |

# &#x20;      Vector Database

# &#x20;             |

# &#x20;             |

# &#x20;         RETRIEVAL

# &#x20;             |

# &#x20;      User Question

# &#x20;             |

# &#x20;       Query Embedding

# &#x20;             |

# &#x20;         Retrieval

# &#x20;             |

# &#x20;         Reranking

# &#x20;             |

# &#x20;     Context + Prompt

# &#x20;             |

# &#x20;            LLM

# &#x20;             |

# &#x20;      Generated Answer

# ```

# 

# \## 4. Composants technologiques

# 

# \### 4.1. Frameworks RAG

# 

# \- \*\*LangChain\*\* : framework pour construire des applications LLM et des pipelines RAG.

# \- \*\*LlamaIndex\*\* : framework spécialisé dans l'ingestion, l'indexation et la recherche de données pour les LLM.

# \- \*\*Haystack\*\* : framework open source pour construire des pipelines de recherche et d'applications RAG.

# \- \*\*Spring AI\*\* : intégration des modèles IA, embeddings et bases vectorielles dans l'écosystème Spring.

# \- \*\*Semantic Kernel\*\* : SDK Microsoft pour intégrer des modèles IA et des fonctions dans des applications.

# 

# \### 4.2. Vector Databases

# 

# Bases de données permettant de stocker et rechercher des vecteurs selon leur similarité.

# 

# \- \*\*Pinecone\*\* : base vectorielle managée.

# \- \*\*Milvus\*\* : base vectorielle open source.

# \- \*\*Weaviate\*\* : base vectorielle avec capacités de recherche sémantique.

# \- \*\*Qdrant\*\* : moteur de recherche vectorielle open source.

# \- \*\*Chroma\*\* : base vectorielle orientée applications IA.

# \- \*\*pgvector\*\* : extension PostgreSQL pour stocker et rechercher des vecteurs.

# \- \*\*Elasticsearch\*\* : moteur de recherche supportant également la recherche vectorielle.

# 

# \### 4.3. Embedding Models

# 

# Modèles permettant de transformer des textes en vecteurs numériques.

# 

# \- \*\*OpenAI Embeddings\*\*

# \- \*\*Cohere Embed\*\*

# \- \*\*BGE (BAAI General Embedding)\*\*

# \- \*\*Sentence Transformers\*\*

# \- \*\*Voyage AI Embeddings\*\*

# 

# \### 4.4. LLM Providers

# 

# Modèles utilisés pour générer les réponses.

# 

# \- \*\*OpenAI\*\* : GPT.

# \- \*\*Anthropic\*\* : Claude.

# \- \*\*Google\*\* : Gemini.

# \- \*\*Meta\*\* : Llama.

# \- \*\*Mistral AI\*\* : Mistral.

# \- \*\*Ollama\*\* : exécution locale de modèles compatibles.

# 

# \## 5. Concepts complémentaires

# 

# \- \*\*Vector Search\*\* : recherche basée sur la proximité entre vecteurs.

# \- \*\*Semantic Search\*\* : recherche basée sur le sens des contenus.

# \- \*\*Hybrid Search\*\* : combinaison de recherche lexicale et vectorielle.

# \- \*\*Reranking\*\* : reclassement des résultats selon leur pertinence.

# \- \*\*Metadata Filtering\*\* : filtrage des documents selon leurs métadonnées.

# \- \*\*Top-K\*\* : nombre de fragments récupérés.

# \- \*\*Similarity Score\*\* : score de proximité entre deux vecteurs.

# \- \*\*Context Window\*\* : quantité maximale de tokens qu'un LLM peut traiter dans son contexte.

# \- \*\*Grounding\*\* : ancrage des réponses dans des sources documentaires.

# \- \*\*Hallucination\*\* : génération d'informations incorrectes ou non fondées.

# 

# \## 6. RAG vs Fine-Tuning

# 

# | RAG | Fine-Tuning |

# |---|---|

# | Ajoute des connaissances via le contexte | Modifie les paramètres du modèle |

# | Utilise des sources externes | Utilise des données d'entraînement |

# | Actualisation via l'indexation | Nécessite un nouvel entraînement |

# | Favorise les réponses documentées | Adapte le comportement du modèle |

# 

# \*\*À retenir :\*\* RAG = Documents + Embeddings + Vector Database + Retrieval + LLM. C'est une architecture d'intégration de connaissances externes dans les applications basées sur les LLM.

