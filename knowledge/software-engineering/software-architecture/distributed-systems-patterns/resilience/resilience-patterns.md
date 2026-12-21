# \# Resilience Patterns

# 

# \## Timeout

# 

# Limite la durée d'attente d'une opération afin d'éviter qu'un composant reste bloqué indéfiniment.

# 

# \- \*\*Concept :\*\* Fault Isolation, Recovery.

# 

# \## Retry

# 

# Relance automatiquement une opération après un échec temporaire.

# 

# \- \*\*Concept :\*\* Fault Tolerance, Recovery.

# 

# \## Backoff

# 

# Augmente progressivement le délai entre les tentatives successives afin de limiter la pression sur un service temporairement indisponible.

# 

# \- \*\*Concept :\*\* Fault Tolerance, Recovery.

# 

# \## Circuit Breaker

# 

# Interrompt temporairement les appels vers un service défaillant afin d'éviter de surcharger ce service et de propager les défaillances.

# 

# \- \*\*Concept :\*\* Fault Isolation, Fault Tolerance.

# 

# \## Fallback

# 

# Fournit une réponse ou un comportement alternatif lorsqu'une opération échoue ou qu'un service devient indisponible.

# 

# \- \*\*Concept :\*\* Graceful Degradation, Fault Tolerance.

# 

# \## Bulkhead

# 

# Isole les ressources utilisées par différents composants afin qu'une défaillance ou une saturation n'affecte pas l'ensemble du système.

# 

# \- \*\*Concept :\*\* Fault Isolation.

# 

# \## Rate Limiting

# 

# Limite le nombre de requêtes acceptées pendant une période donnée afin de protéger un service contre la surcharge.

# 

# \- \*\*Concept :\*\* Fault Tolerance, High Availability.

# 

# \## Load Balancing

# 

# Distribue les requêtes entre plusieurs instances d'un service afin de répartir la charge et de maintenir la disponibilité.

# 

# \- \*\*Concept :\*\* Redundancy, High Availability.

# 

# \## Health Check

# 

# Vérifie périodiquement l'état de fonctionnement d'un composant ou d'un service afin de détecter son indisponibilité.

# 

# \- \*\*Concept :\*\* High Availability, Fault Isolation.

# 

# \## Idempotency

# 

# Garantit qu'une même opération exécutée plusieurs fois produit le même effet métier qu'une seule exécution.

# 

# \- \*\*Concept :\*\* Fault Tolerance, Recovery.

# 

# \## Backpressure

# 

# Régule le flux de données entre un producteur et un consommateur afin d'éviter que le consommateur soit submergé par un volume de données supérieur à sa capacité de traitement.

# 

# \- \*\*Concept :\*\* Fault Tolerance, High Availability, Graceful Degradation.

# 

# \## Queue-Based Load Leveling

# 

# Utilise une file d'attente pour absorber les variations de charge et réguler le traitement des requêtes selon la capacité des consommateurs.

# 

# \- \*\*Concept :\*\* Fault Tolerance, Graceful Degradation.

# 

# \## Graceful Shutdown

# 

# Permet à un service de terminer proprement ses opérations en cours avant son arrêt, sans interrompre brutalement les traitements.

# 

# \- \*\*Concept :\*\* Recovery, High Availability.

# 

# \## Caching

# 

# Conserve temporairement des données fréquemment utilisées afin de réduire les dépendances aux services distants et d'améliorer la disponibilité des réponses.

# 

# \- \*\*Concept :\*\* Graceful Degradation, High Availability.

