# userManagement
UserManagement est une API REST de gestion d'utilisateurs  évolutive, développée avec Spring Boot 4.0.6 et Java 17.
# UserManagement API 

Une API REST robuste et scalable de gestion d'utilisateurs construite avec **Spring Boot 4** et **Java 17**. Ce projet sert de backend moderne, appliquant les patrons de conception de transfert de données (DTO), la validation d'entrées stricte, et une architecture propre prête pour le déploiement Cloud.

##  Technologies & Outils utilisés

* **Java 17** (Temurin JDK)
* **Spring Boot 4.0.6**
* **Spring Data JPA** & **PostgreSQL** (Production) / **MySQL** (Local)
* **Lombok** (Réduction du code passe-partout)
* **MapStruct** & **ModelMapper** (Mapping d'objets Entity <-> DTO)
* **Springdoc OpenAPI 3** (Documentation Swagger UI)
* **Docker** & **Render Blueprints** (Déploiement et conteneurisation)

---

## Architecture du Projet

Le projet suit une architecture classique en couches :
1.  **Entity** : Représentation des tables de la base de données (`User`).
2.  **Repository** : Couche d'accès aux données héritant de `JpaRepository`.
3.  **Service** : Logique métier (Interfaces + Implémentations).
4.  **DTO (Data Transfer Object)** : Objets d'échange pour sécuriser et filtrer les données entrantes/sortantes (`UserDto`, `UserDtoRequest`).
5.  **Controller** : Point d'entrée de l'API exposant les routes REST.
6.  **Exception** : Gestion centralisée des erreurs (`GlobalExceptionHandler`).

---

##  Principaux Points d'Entrée de l'API (Endpoints)

L'ensemble des routes est préfixé par `/users`.

| Méthode | URL | Description | Statut HTTP attendu |
| :--- | :--- | :--- | :--- |
| **POST** | `/users/create` | Créer un nouvel utilisateur | `201 Created` |
| **GET** | `/users/{id}` | Récupérer un utilisateur par son ID | `200 OK` ou `404` |
| **GET** | `/users/all` | Récupérer la liste de tous les utilisateurs | `200 OK` |
| **PUT** | `/users/{id}` | Modifier les informations d'un utilisateur | `200 OK` |
| **DELETE** | `/users/{id}` | Supprimer un utilisateur | `200 OK` |

---

## Documentation de l'API (Swagger)

Une fois l'application démarrée, vous pouvez visualiser, tester et interagir directement avec l'API via l'interface interactive Swagger UI à l'adresse suivante :

 **[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

---

##  Installation et Lancement en Local

### Prérequis
* Java 17 installé.
* Maven 3.x installé (ou utiliser le wrapper `./mvnw`).
* Une base de données PostgreSQL ou MySQL active.

### Étapes
1.  **Cloner le projet** :
    ```bash
    git clone https://github.com/leonel2370/userManagement
    cd UserManagement
    ```

2.  **Configurer la base de données** :
    Modifiez le fichier `src/main/resources/application.properties` en y ajoutant vos identifiants locaux dans la variable `DATABASE_URL` ou en décommentant une configuration classique.

3.  **Compiler et lancer l'application** :
    ```bash
    ./mvnw clean spring-boot:run
    ```
    L'application sera accessible sur `http://localhost:8080`.

---

##  Déploiement sur Render

Ce projet est configuré pour un déploiement automatisé "Zéro Configuration" sur **Render** via le fichier `render.yaml` (Blueprint).

1.  Poussez ce code sur votre dépôt **GitHub**.
2.  Allez sur votre tableau de bord **Render**.
3.  Cliquez sur **New +** > **Blueprint**.
4.  Sélectionnez ce dépôt et cliquez sur **Apply**.
5.  Render provisionnera automatiquement une base de données **PostgreSQL** et déploiera l'API Web via le **Dockerfile**.

---
✉️ **Contact** : Leonel Nono - [ncleonel@3gmail.com](mailto:ncleonel@3gmail.com) - [Portfolio](https://leonel2370.github.io/)
