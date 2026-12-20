
<p align="center">
    <strong>Course Manager API</strong>
</p>

<p align="center">
  <strong>API REST de gestion des cours</strong><br>
  Application backend développée avec Java et Spring Boot.
</p>

---

## 1. Présentation du projet

**Course Manager API** est une application backend conçue pour gérer les informations relatives aux cours à travers une API REST.

Elle permet notamment de consulter les cours, d'effectuer des recherches et de récupérer les données sous forme de réponses JSON.

Le projet repose sur une architecture backend organisée en couches afin de faciliter la maintenance, l'évolution et la séparation des responsabilités.

### Objectifs

- Exposer des ressources à travers une API REST.
- Assurer la gestion des cours.
- Faciliter la consultation et la recherche des cours.
- Proposer une pagination et un tri des résultats.
- Fournir une documentation technique de l'API.
- Faciliter les tests des endpoints avec Postman.

---

## 2. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java | Langage de programmation |
| Spring Boot | Framework backend |
| Spring Web | Création des API REST |
| Spring Data JPA | Accès aux données |
| Maven | Gestion des dépendances et du build |
| Postman | Tests et validation des endpoints |
| OpenAPI / Swagger | Documentation de l'API |
| JSON | Format d'échange des données |

---

## 3. Architecture du projet

Le projet suit une architecture en couches :

```text
src/
└── main/
    └── java/
        └── rest/
            └── service_web/
                └── course_manager/
                    ├── CourseManagerApplication.java
                    ├── controller/
                    ├── service/
                    ├── repository/
                    ├── entity/
                    ├── dto/
                    └── mapper/
                    └── config/
```

---

## 4. Prérequis

Avant de démarrer le projet, assure-toi de disposer des outils suivants :

| Outil | Version recommandée | Utilisation |
|---|---|---|
| Java JDK | 21 | Exécution de l'application |
| Maven | 3.9+ | Gestion des dépendances |
| PostgreSQL | 15+ | Base de données relationnelle |
| Postman | Dernière version | Tests des API REST |
| Git | Dernière version | Gestion du code source |

Vérifier les installations :

```bash
java -version
mvn -version
psql --version
git --version
```

Si ce n'est pas le cas, veuillez procéder à leur instalation.

### Clonage du projet

vous pouvez télécharger directement ou exécuter les commandes suivantes

Ouvrez un terminal 
```bash
git clone <URL_DU_REPOSITORY>
```
Accéder au répertoire du projet :

```bash
cd course-manager
```


```bash
cd course-manager
```

Accéder à PostgreSQL pour 
```bash
sudo -u postgres psql
```
Créer la base de données

```bash
CREATE DATABASE course_manager_db;
```

Créer un utilisateur dédié 

```bash
CREATE USER course_manager_user
WITH PASSWORD 'change_me';
```

Accorder les privilèges

```bash
GRANT ALL PRIVILEGES ON DATABASE course_manager_db
TO course_manager_user;
```


#### Ceci est la configuration pour un fichier .yaml

```bash
spring:
  application:
    name: course-manager

  datasource:
    url: jdbc:postgresql://localhost:5432/course_manager_db
    username: Nom_de_l_utilisateur
    password: Nom_de_la_base_de_donnee
    driver-class-name: org.postgresql.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
    properties:
      hibernate:
        format_sql: true

server:
  port: 8081
  servlet:
    context-path: /api/cmg
  
```

#### Exécution du projet

```bash
mvn spring-boot:run
```

### Le lien pour tester su OPenIA

```bash
http://localhost:8081/api/cmg/swagger-ui/index.html
```
