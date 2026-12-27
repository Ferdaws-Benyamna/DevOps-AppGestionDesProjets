# DevOps-AppGestionDesProjets

## 1. Présentation du projet

Ce dépôt contient une application de gestion de projets composée d'un backend Spring Boot et d'un frontend Angular, réalisée dans le cadre du module DevOps à ESPRIT.

Le projet permet de mettre en pratique les concepts suivants :

- Gestion du code source avec Git et GitHub.
- Intégration continue (CI) avec Jenkins.
- Compilation et génération des livrables avec Maven.
- Conteneurisation du backend avec Docker.
- Publication des images Docker sur Docker Hub.
- Livraison continue (CD) automatisée avec Jenkins.
- Déploiement du backend et de la base de données MySQL dans des conteneurs Docker.

## 2. Structure du projet

```text
DevOps-AppGestionDesProjets/
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/tn/esprit/backend/
│   │       │   ├── entity/
│   │       │   ├── repository/
│   │       │   ├── service/
│   │       │   └── controller/
│   │       └── resources/
│   │           └── application.properties
│   ├── pom.xml
│   └── mvnw
│
├── frontend/
│   ├── src/
│   ├── package.json
│   └── ...
│
├── Dockerfile
├── Jenkinsfile
└── README.md
```

## 3. Modèle de données

Le projet simule une application de gestion de projets pour une organisation composée d'entreprises, d'équipes et de projets.

| Entité | Description |
|---|---|
| `Entreprise` | Possède un nom et une adresse, regroupe plusieurs équipes |
| `Equipe` | Appartient à une entreprise, possède un nom et une spécialité |
| `Projet` | Sujet de travail partagé entre plusieurs équipes |
| `ProjetDetaille` | Contient les détails techniques d'un projet : technologie, coût provisoire et date de début |

## 4. Technologies utilisées

| Couche | Technologie |
|---|---|
| Backend | Spring Boot 4.1.0 |
| Langage | Java 17 |
| Persistance | Spring Data JPA |
| ORM | Hibernate |
| Base de données | MySQL 8.0 |
| Frontend | Angular |
| Build backend | Maven |
| Build frontend | npm |
| Intégration continue | Jenkins |
| Livraison continue | Jenkins Pipeline |
| Conteneurisation | Docker |
| Registry | Docker Hub |
| Gestion du code source | Git et GitHub |
| Environnement | Ubuntu WSL |

## 5. Prérequis

Les outils nécessaires pour réaliser le projet :

| Outil | Version utilisée |
|---|---|
| Java JDK | 17 |
| Maven | 3.10.2 |
| Docker Engine | 29.10.1 |
| Docker Compose Plugin | 5.8.1 |
| Jenkins | Installé sous Ubuntu WSL |
| MySQL | 8.0 |
| Git | 2.53.0 |
| Node.js et npm | Pour le frontend Angular |

## 6. Configuration de la base de données

Le backend utilise MySQL comme système de gestion de base de données.

Le fichier de configuration est :

`backend/src/main/resources/application.properties`

Configuration utilisée pour le déploiement Docker :

```properties
spring.application.name=backend

spring.datasource.url=jdbc:mysql://mysql:3306/test_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Le nom `mysql` correspond au nom du conteneur MySQL utilisé comme adresse réseau par le backend.

La base de données `test_db` est créée automatiquement si elle n'existe pas.

**Remarque :** pour exécuter le backend directement sur la machine, hors Docker, l'adresse de connexion doit être adaptée à `localhost`.

## 7. Lancement local du projet

### 7.1 Backend — Spring Boot

Depuis le répertoire du projet :

```bash
cd backend
chmod +x mvnw
./mvnw spring-boot:run
```

Le backend démarre sur :

`http://localhost:8080`

### 7.2 Frontend — Angular

Dans un deuxième terminal :

```bash
cd frontend
npm install
ng serve -o
```

L'application frontend est accessible sur :

`http://localhost:4200`

## 8. Endpoints REST disponibles

### Entreprise — `/entreprise`

| Méthode | URL | Description |
|---|---|---|
| GET | `/entreprise/all` | Lister toutes les entreprises |
| GET | `/entreprise/get/{id}` | Obtenir une entreprise par ID |
| POST | `/entreprise/add` | Ajouter une entreprise |
| PUT | `/entreprise/update` | Modifier une entreprise |
| DELETE | `/entreprise/delete/{id}` | Supprimer une entreprise |

### Équipe — `/equipe`

| Méthode | URL | Description |
|---|---|---|
| GET | `/equipe/all` | Lister toutes les équipes |
| GET | `/equipe/get/{id}` | Obtenir une équipe par ID |
| POST | `/equipe/add` | Ajouter une équipe |
| PUT | `/equipe/update` | Modifier une équipe |
| DELETE | `/equipe/delete/{id}` | Supprimer une équipe |
| GET | `/equipe/by-entreprise/{entrepriseId}` | Lister les équipes d'une entreprise |
| PUT | `/equipe/assign-entreprise/{equipeId}/{entrepriseId}` | Affecter une équipe à une entreprise |
| PUT | `/equipe/assign-projet/{equipeId}/{projetId}` | Affecter une équipe à un projet |

### Projet — `/projet`

| Méthode | URL | Description |
|---|---|---|
| GET | `/projet/all` | Lister tous les projets |
| GET | `/projet/get/{id}` | Obtenir un projet par ID |
| POST | `/projet/add` | Ajouter un projet |
| PUT | `/projet/update` | Modifier un projet |
| DELETE | `/projet/delete/{id}` | Supprimer un projet |

### Projet détaillé — `/projet-detaille`

| Méthode | URL | Description |
|---|---|---|
| GET | `/projet-detaille/all` | Lister les projets détaillés |
| GET | `/projet-detaille/get/{id}` | Obtenir un projet détaillé |
| GET | `/projet-detaille/by-projet/{projetId}` | Lister les détails d'un projet |
| POST | `/projet-detaille/add` | Ajouter un projet détaillé |

## 9. Intégration continue et livraison continue (CI/CD)

Le projet utilise Jenkins pour automatiser le processus de construction et de déploiement.

Le fichier `Jenkinsfile`, situé à la racine du dépôt, définit le pipeline.

### 9.1 Étapes du pipeline Jenkins

| Étape | Description |
|---|---|
| Checkout Git | Récupération du code source depuis GitHub |
| Build Maven | Compilation du backend et génération du fichier JAR |
| Docker Build | Construction de l'image Docker |
| Docker Push | Publication de l'image sur Docker Hub |
| Deploy MySQL | Création et démarrage du conteneur MySQL |
| Deploy Backend | Récupération de l'image publiée et démarrage du backend |
| Verification | Vérification des conteneurs et consultation des logs |

### 9.2 Docker Hub

L'image Docker du backend est publiée dans le dépôt :

`ferdawsbenyamna/backend-app:latest`

Le dépôt Docker Hub est privé.

Les identifiants Docker Hub sont stockés dans Jenkins Credentials avec l'identifiant :

`dockerhub-credentials`

Le token est injecté de manière sécurisée pendant l'exécution du pipeline et n'est pas écrit directement dans le Jenkinsfile.

## 10. Conteneurisation avec Docker

### 10.1 Dockerfile

Le Dockerfile situé à la racine du projet permet de construire l'image du backend à partir du fichier JAR généré par Maven.

```dockerfile
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY backend/target/backend-1.0.0.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
```

### 10.2 Architecture des conteneurs

Deux conteneurs sont utilisés pour le déploiement :

| Conteneur | Image | Port |
|---|---|---|
| `mysql` | `mysql:8.0` | 3306 |
| `backend-app` | `ferdawsbenyamna/backend-app:latest` | 8081 vers 8080 |

Les deux conteneurs communiquent à travers un réseau Docker nommé `app-network`.

Le backend utilise le nom du conteneur `mysql` pour accéder à la base de données.

### 10.3 Commandes de vérification

Afficher les conteneurs actifs :

```bash
docker ps
```

Afficher les logs du backend :

```bash
docker logs backend-app
```

Afficher les images Docker :

```bash
docker images
```

## 11. Vérification du déploiement

### 11.1 Vérification des conteneurs

La commande suivante permet de vérifier que les deux conteneurs sont actifs :

```bash
docker ps
```

Les conteneurs attendus sont :

- `mysql`
- `backend-app`

### 11.2 Vérification des logs Spring Boot

```bash
docker logs backend-app
```

Les logs permettent de confirmer :

- Le démarrage de Spring Boot.
- Le démarrage du serveur Tomcat sur le port 8080.
- L'initialisation de Hibernate.
- La connexion réussie à MySQL.

### 11.3 Test de l'API REST

L'endpoint suivant a été testé :

`http://localhost:8081/equipe/all`

Le backend retourne les équipes enregistrées au format JSON.

Exemple de réponse obtenue :

```json
[
  {
    "id": 1,
    "nom": "Equipe Test",
    "specialite": "Developpement",
    "entreprise": null
  }
]
```

Le code HTTP retourné est `200 OK`.

### 11.4 Vérification de la persistance

Les conteneurs MySQL et Backend ont été redémarrés.

Après leur redémarrage, l'équipe enregistrée était toujours disponible à travers l'endpoint `/equipe/all`.

Ce test confirme que les données restent présentes dans la base MySQL après le redémarrage des conteneurs.

## 12. Conclusion

Cet atelier a permis de mettre en œuvre un processus de livraison continue avec Jenkins et Docker.

Le pipeline automatise la récupération du code source, la compilation du backend, la construction de l'image Docker, sa publication sur Docker Hub et le déploiement des conteneurs MySQL et Spring Boot.

Les tests réalisés ont confirmé le bon fonctionnement du backend, sa connexion à MySQL, l'accessibilité des endpoints REST et la persistance des données après redémarrage.

---

**ESPRIT — UP ASI**

Module : DevOps

Projet : Application de Gestion des Projets
