# Design Pattern Factory

## Définition

Le **Factory Pattern** est un patron de conception créationnel (*Creational Design Pattern*) qui permet de centraliser la création ou la sélection d'objets sans exposer à leur utilisateur les détails de leur instanciation.

L'objectif est de séparer la logique de création des objets de la logique métier.

## Exemple

### 1. Interface

```java
public interface Notification {
    void envoyer(String message);
}
```

### 2. Implémentations

```java
public class EmailNotification implements Notification {

    @Override
    public void envoyer(String message) {
        System.out.println("Email envoyé : " + message);
    }
}
```

```java
public class SmsNotification implements Notification {

    @Override
    public void envoyer(String message) {
        System.out.println("SMS envoyé : " + message);
    }
}
```

### 3. Factory

La Factory sélectionne et instancie l'implémentation appropriée.

```java
public class NotificationFactory {

    public Notification create(String type) {
        return switch (type) {
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SmsNotification();
            default -> throw new IllegalArgumentException("Type inconnu");
        };
    }
}
```

### 4. Utilisation

```java
Notification notification =
        notificationFactory.create("EMAIL");

notification.envoyer("Bonjour");
```

## Factory vs Strategy vs Spring

| Mécanisme | Rôle |
|---|---|
| Factory | Centraliser la création ou la sélection des objets |
| Strategy | Encapsuler des comportements interchangeables |
| `@Primary` | Définir l'implémentation Spring par défaut |
| `@Qualifier` | Désigner explicitement un bean Spring |

## À retenir

- **Factory** : qui doit créer ou fournir l'objet ?
- **Strategy** : quel comportement doit être exécuté ?
- Les deux patterns peuvent être utilisés ensemble.
- Avec Spring, une Factory peut sélectionner des beans déjà instanciés et injectés, sans utiliser `new`.