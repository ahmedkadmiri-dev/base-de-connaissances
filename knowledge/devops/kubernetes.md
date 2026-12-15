# Kubernetes

## 1. Définition

**Kubernetes (K8s)** est une plateforme open source d'orchestration de conteneurs permettant d'automatiser leur déploiement, leur exécution, leur mise à l'échelle et leur supervision sur un ensemble de machines.

Contrairement à Docker Compose, qui gère principalement des environnements multi-conteneurs, Kubernetes orchestre des conteneurs sur plusieurs machines (Cluster).

## 2. Architecture Kubernetes

Un Cluster Kubernetes est composé de deux catégories de nœuds :

### Control Plane (Master)

Responsable de la gestion et de l'orchestration du cluster.

- **API Server** : point d'entrée de communication avec le cluster.
- **Scheduler** : sélectionne le Worker Node sur lequel un Pod sera exécuté.
- **Controller Manager** : surveille l'état du cluster et veille à ce que l'état réel corresponde à l'état souhaité.
- **etcd** : base de données distribuée stockant l'état et la configuration du cluster.

### Worker Node

Machine sur laquelle les applications sont exécutées.

- **Kubelet** : agent qui communique avec le Control Plane et garantit l'exécution des Pods.
- **Container Runtime** : exécute les conteneurs (containerd, CRI-O).
- **Kube-proxy** : participe à la gestion des communications réseau et des Services Kubernetes.

## 3. Concepts essentiels

| Concept | Définition |
|---|---|
| Cluster | Ensemble des machines Kubernetes. |
| Node | Machine physique ou virtuelle du cluster. |
| Pod | Plus petite unité déployable, contenant un ou plusieurs conteneurs. |
| Deployment | Définit le nombre de Pods souhaités et gère leurs mises à jour. |
| ReplicaSet | Garantit le nombre souhaité de Pods. |
| Service | Fournit un point d'accès réseau stable aux Pods. |
| Ingress | Gère l'accès HTTP/HTTPS externe aux Services. |
| ConfigMap | Stocke la configuration non sensible. |
| Secret | Stocke des données sensibles. |
| Namespace | Permet de séparer logiquement les ressources du cluster. |
| PersistentVolume | Ressource de stockage persistante. |

## 4. Mécanisme de déploiement

Kubernetes fonctionne selon le principe de l'état souhaité (*Desired State*).

1. Le développeur définit les ressources dans un fichier YAML.
2. Le fichier est envoyé au Control Plane via l'API Server.
3. Le Scheduler sélectionne un Worker Node pour chaque Pod à planifier.
4. Le Kubelet du Worker Node demande au runtime de démarrer les conteneurs.
5. Les Controllers surveillent continuellement l'état du cluster et corrigent les écarts.

## 5. Fichier YAML – Déploiement

Le fichier YAML est un manifeste déclaratif décrivant les ressources Kubernetes à créer et leur configuration.

Il est généralement appliqué depuis une machine disposant de `kubectl` et d'un accès au cluster. Il n'est pas exécuté directement par le Master : l'API Server reçoit et traite les déclarations.

### Exemple : Deployment

```yaml
apiVersion: apps/v1
kind: Deployment

metadata:
  name: moteur-financier

spec:
  replicas: 2

  selector:
    matchLabels:
      app: moteur-financier

  template:
    metadata:
      labels:
        app: moteur-financier

    spec:
      containers:
        - name: moteur-financier
          image: registry.example.com/moteur-financier:1.0
          ports:
            - containerPort: 8887
```

**À retenir :**
- `kind` : type de ressource Kubernetes.
- `metadata` : identité de la ressource.
- `replicas` : nombre de Pods souhaités.
- `image` : image Docker à déployer.
- `containerPort` : port applicatif du conteneur.
- `selector` : identifie les Pods gérés par le Deployment.

Le Scheduler choisit automatiquement le Worker Node. On peut aussi définir des contraintes de placement avec `nodeSelector`, `nodeAffinity` ou `nodeName`.

### Exemple : Service

Permet d'exposer les Pods via une adresse réseau stable.

```yaml
apiVersion: v1
kind: Service

metadata:
  name: moteur-financier-service

spec:
  selector:
    app: moteur-financier

  ports:
    - port: 80
      targetPort: 8887

  type: ClusterIP
```

- `ClusterIP` : accès interne au cluster.
- `NodePort` : exposition via un port des Nodes.
- `LoadBalancer` : exposition via un répartiteur de charge externe compatible.

## 6. Commandes Kubernetes essentielles

L'outil en ligne de commande est **kubectl**.

| Commande | Rôle |
|---|---|
| `kubectl get nodes` | Liste les Workers et le Control Plane. |
| `kubectl get pods` | Liste les Pods. |
| `kubectl get deployments` | Liste les Deployments. |
| `kubectl get services` | Liste les Services. |
| `kubectl get all` | Liste plusieurs ressources courantes. |
| `kubectl apply -f deployment.yaml` | Applique un manifeste YAML. |
| `kubectl delete -f deployment.yaml` | Supprime les ressources définies. |
| `kubectl describe pod nom` | Affiche les détails d'un Pod. |
| `kubectl logs nom-pod` | Consulte les logs. |
| `kubectl exec -it nom-pod -- sh` | Ouvre un terminal dans un Pod. |
| `kubectl scale deployment nom --replicas=3` | Modifie le nombre de réplicas. |
| `kubectl get pods -o wide` | Affiche notamment le Worker Node hébergeant chaque Pod. |

## 7. Docker vs Kubernetes

| Docker | Kubernetes |
|---|---|
| Construit et exécute des conteneurs. | Orchestre les conteneurs. |
| Dockerfile : construit une image. | YAML : déclare les ressources souhaitées. |
| Docker Compose : exécution multi-conteneurs. | Deployment, Service, Ingress... |
| Gestion principalement locale ou sur un Host. | Gestion distribuée sur plusieurs Nodes. |

## 8. À retenir

- **Cluster** : ensemble de machines Kubernetes.
- **Control Plane** : cerveau du cluster.
- **Worker Node** : machine exécutant les applications.
- **Scheduler** : décide où placer les Pods.
- **Pod** : unité de déploiement.
- **Deployment** : garantit le nombre de Pods souhaités.
- **Service** : point d'accès réseau stable.
- **YAML** : décrit l'état souhaité des ressources.
- **kubectl** : outil de communication avec le cluster.

**Principe fondamental :** on déclare dans des fichiers YAML ce que l'on souhaite déployer ; Kubernetes se charge de rapprocher en permanence l'état réel du cluster de cet état souhaité.