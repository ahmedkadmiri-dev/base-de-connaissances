# Spring Boot Segregation

## 1. Présentation

`spring-boot-segregation` est un module partagé permettant de centraliser le contrôle de ségrégation des données entre les utilisateurs authentifiés.

Il permet de vérifier qu'un utilisateur possède bien les droits d'accès à une ressource avant l'exécution d'une méthode métier.

Le module récupère automatiquement l'identifiant utilisateur (CIN, matricule...) depuis le contexte Spring Security, puis vérifie son appartenance à la ressource en base de données.

L'autorisation peut être appliquée directement sur les méthodes métier avec `@PreAuthorize`.

## 2. Fonctionnement

Le module prend en charge deux types de ségrégation :

- **DIRECT** : vérification sur une seule table.
- **JOIN** : vérification sur deux tables liées par une clé étrangère.

Pour les règles complexes (plusieurs jointures, sous-requêtes ou règles métier spécifiques), le contrôle reste implémenté directement dans le microservice.

### DIRECT

La ressource contient directement l'identifiant de son propriétaire.

Exemple : table `DOSSIER` contenant les colonnes `ID` et `CIN`.

```sql
SELECT 1
FROM DOSSIER
WHERE ID = ?
  AND CIN = ?
```

### JOIN

L'identifiant du propriétaire est récupéré depuis une deuxième table liée à la ressource.

Exemple :

- `CREDIT` contient `ID` et `ID_TIERS`.
- `TIERS` contient `ID` et `CIN`.

```sql
SELECT 1
FROM CREDIT c
INNER JOIN TIERS t ON t.ID = c.ID_TIERS
WHERE c.ID = ?
  AND t.CIN = ?
```

## 3. Configuration

La configuration est déclarée dans le `application.yml` du microservice.

```yaml
segregation:
  enabled: true

  # Nom du claim JWT contenant l'identifiant utilisateur
  user-claim: cin

  rules:
    # Ségrégation avec jointure
    credit:
      type: JOIN
      table: CREDIT
      resource-column: ID
      join:
        table: TIERS
        resource-foreign-key: ID_TIERS
        user-id-column: ID
        user-column: CIN

    # Ségrégation directe
    dossier:
      type: DIRECT
      table: DOSSIER
      resource-column: ID
      user-column: CIN
```

### Propriétés

| Propriété | Description |
|---|---|
| `segregation.enabled` | Active ou désactive le module |
| `segregation.user-claim` | Nom du claim JWT contenant l'identifiant utilisateur |
| `rules` | Liste des règles de ségrégation |
| `type` | Type de contrôle : `DIRECT` ou `JOIN` |
| `table` | Table principale contenant la ressource |
| `resource-column` | Colonne identifiant la ressource |
| `user-column` | Colonne contenant l'identifiant utilisateur (DIRECT) |
| `join.table` | Deuxième table contenant les informations du propriétaire |
| `join.resource-foreign-key` | Clé étrangère présente dans la table principale |
| `join.user-id-column` | Clé primaire de la deuxième table |
| `join.user-column` | Colonne contenant l'identifiant utilisateur dans la deuxième table |

Le `user-claim` est global au microservice. Il est commun à toutes les ressources configurées.

## 4. Utilisation avec @PreAuthorize

Le module expose le service `SegregationService`, qui permet de vérifier l'autorisation d'accès à une ressource.

```java
public interface SegregationService {

    boolean isAuthorized(String resource, Object resourceId);
}
```

Le service est utilisé directement dans les annotations Spring Security.

**Exemple : accès à un crédit**

```java
@PreAuthorize("@segregationService.isAuthorized('credit', #id)")
public Credit getById(Long id) {

    return creditRepository.findById(id)
            .orElseThrow(() ->
                    new EntityNotFoundException("Crédit introuvable"));
}
```

La règle `credit` est automatiquement récupérée depuis la configuration. Le module applique la stratégie `JOIN`.

**Exemple : accès à un dossier**

```java
@PreAuthorize("@segregationService.isAuthorized('dossier', #id)")
public Dossier getById(Long id) {

    return dossierRepository.findById(id)
            .orElseThrow(() ->
                    new EntityNotFoundException("Dossier introuvable"));
}
```

La règle `dossier` utilise la stratégie `DIRECT`.

Aucune requête SQL n'est nécessaire dans le microservice pour ces deux scénarios.

## 5. Récupération de l'identifiant utilisateur

Le module réutilise `CurrentPrincipal` fourni par `spring-boot-security`.

```java
CurrentPrincipal.getClaim("cin");
```

Le nom du claim est configurable via `segregation.user-claim`.

L'identifiant utilisateur est récupéré depuis le JWT authentifié. Il n'est jamais fourni par le client HTTP.

## 6. Architecture et responsabilités

| spring-boot-segregation | Microservice |
|---|---|
| Gestion des stratégies `DIRECT` et `JOIN` | Configuration des règles |
| Récupération du claim via Security | Définition des tables et colonnes |
| Construction des requêtes SQL | Application des annotations `@PreAuthorize` |
| Exécution des contrôles JDBC | Gestion des règles métier complexes |
| Vérification de l'appartenance à la ressource | Gestion des repositories métier |

Le module utilise le `JdbcTemplate` fourni par le microservice. Il ne définit pas sa propre datasource.

## 7. Sécurité et bonnes pratiques

- Les noms des tables et colonnes doivent être validés avant la construction des requêtes SQL.
- Les valeurs `resourceId` et identifiant utilisateur doivent être transmises via des paramètres JDBC.
- Le claim utilisateur doit provenir exclusivement du contexte Spring Security.
- En l'absence d'identifiant utilisateur ou de ressource, l'accès est refusé.
- Une erreur technique SQL ne doit pas être transformée silencieusement en refus d'accès.
- Les règles de ségrégation complexes restent sous la responsabilité du microservice.
- Les méthodes protégées doivent être interceptées par Spring Security grâce à `@EnableMethodSecurity`.

## 8. Dépendances

Le microservice doit disposer des modules nécessaires :

- `spring-boot-security`
- `spring-boot-segregation`

Il doit également disposer d'un `JdbcTemplate` configuré et d'un mécanisme d'authentification Spring Security.

## 9. Limites du module

Le starter couvre volontairement les cas génériques :

- Une table avec une colonne propriétaire (`DIRECT`).
- Deux tables liées par une seule jointure (`JOIN`).

Les cas nécessitant plusieurs jointures, des règles conditionnelles ou des traitements métier spécifiques doivent être développés dans le microservice concerné.

**Objectif :** mutualiser les contrôles de ségrégation récurrents tout en conservant la responsabilité des règles métier au niveau des microservices.