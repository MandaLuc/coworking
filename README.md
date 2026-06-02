# Coworking

Application web de gestion de réservations d'espaces de coworking, développée avec **Spring Boot**, **Thymeleaf** et **PostgreSQL**.

## Fonctionnalités principales

- Authentification simple (email + mot de passe)
- Tableau client des espaces réservés par créneau horaire (`/client/reservations`)
- Tableau administrateur avec :
  - chiffre d'affaires payé / impayé
  - top des créneaux les plus réservés
  - filtrage du chiffre d'affaires par plage de dates

## Stack technique

- Java 17
- Spring Boot 3.4.x
- Spring MVC + Thymeleaf
- Spring Data JPA
- PostgreSQL
- Maven Wrapper (`mvnw`)

## Prérequis

- JDK 17+
- PostgreSQL (port `5432`)

## Configuration

La configuration actuelle est dans :

`src/main/resources/application.properties`

Valeurs par défaut :

- Base : `coworking`
- Utilisateur : `postgres`
- Mot de passe : définissez votre mot de passe local PostgreSQL (ex: `your_postgres_password`)

> Pensez à adapter ces valeurs à votre environnement local avant exécution et à ne jamais versionner de mot de passe réel.

## Démarrage du projet

Depuis la racine du dépôt :

```bash
bash ./mvnw spring-boot:run
```

Application disponible sur `http://localhost:8080`.

## Routes utiles

- `GET /auth` : page de connexion
- `POST /login` : soumission du formulaire de connexion
- `GET /client/reservations` : visualisation des réservations côté client
- `GET /reservation/dashboard` : tableau de bord administrateur
- `GET /reservation/chiffreAffaire/dates?dateDebut=YYYY-MM-DD&dateFin=YYYY-MM-DD` : filtre CA par période

## Build et tests

```bash
# Build
bash ./mvnw -DskipTests package

# Tests
bash ./mvnw test
```

> Les tests chargent le contexte Spring et nécessitent une base PostgreSQL accessible (sinon échec de connexion).

## Données de base

Le dossier `conception/` contient des fichiers de conception et un script de données (`base.sql`) pour initialiser des statuts, espaces, réservations et configuration horaire.