# Microservices de Gestion des Commandes et Produits

## Description

Ce projet est une implémentation professionnelle d’un système distribué basé sur l’architecture microservices, visant à gérer de manière efficace un cycle complet de vente (commandes et produits). Il illustre les meilleures pratiques modernes en matière de développement backend avec Spring Boot, en mettant l'accent sur la scalabilité, la modularité, la sécurité (JWT), la découverte dynamique (Eureka), le routage centralisé (Gateway), et la communication interservices (RestTemplate).

Il s’adresse à toute entreprise ou équipe technique souhaitant adopter une architecture flexible et robuste dans le cadre d’une digitalisation de leurs services métiers.

 ## Objectif du projet
L’objectif de ce projet est de mettre en place une architecture microservices permettant à un Order-Service de récupérer les données produits depuis un Product-Service à l’aide de RestTemplate, via une communication interservices dynamique rendue possible grâce à Eureka. Le tout est sécurisé par un API Gateway utilisant JWT pour authentifier les requêtes.

---

## Présentation Générale

Ce projet met en œuvre une architecture microservices distribuée pour gérer les commandes et les produits dans un environnement scalable, sécurisé et maintenable. Il s’appuie sur l’écosystème Spring Boot et plusieurs technologies modernes pour garantir robustesse, communication fluide, découverte de services, sécurité et documentation.

## Architecture Microservices

| Microservice       | Port  | Description                                                                 |
|--------------------|-------|-----------------------------------------------------------------------------|
| Order-Service      | 8056  | Gestion des commandes client (CRUD, logique métier).                        |
| Product-Service    | 8040  | Gestion des produits (CRUD, catalogue produits).                            |
| Gateway-Service    | 8077  | Point d’entrée unique – routage, filtrage et sécurité via JWT.              |
| Eureka Server      | 6761  | Service discovery (enregistrement et localisation dynamique des services).  |
| Auth Service       | -     | Authentification/autorisation par JWT (si séparé).                          |

## Technologies

| Technologie           | Rôle                                                                              |
|-----------------------|------------------------------------------------------------------------------------|
| Java 17+              | Langage principal                                                                 |
| Spring Boot 3.4       | Framework principal                                                               |
| Spring Data JPA       | Gestion de la persistance                                                         |
| PostgreSQL            | Base de données relationnelle                                                     |
| Spring Cloud Gateway  | API Gateway centralisé                                                            |
| Eureka Server         | Découverte et enregistrement des services                                         |
| JWT                   | Sécurité des endpoints (authentification/autorisation)                           |
| RestTemplate          | Communication HTTP entre services                                                 |
| Swagger / OpenAPI     | Documentation interactive des endpoints                                           |
| JUnit & Mockito       | Tests unitaires                                                                   |
| Docker (à venir)      | Conteneurisation et déploiement cloud                                             |

## Endpoints API REST par Service

### Product-Service (`http://localhost:8040`)
| Méthode | URL                            | Description                    |
|---------|--------------------------------|--------------------------------|
| POST    | `/api/product/save`            | Ajouter un produit             |
| GET     | `/api/product`                | Récupérer tous les produits    |
| PUT     | `/api/products/update/{id}`    | Mettre à jour un produit       |
| DELETE  | `/api/products/delete/{id}`    | Supprimer un produit par ID    |
| GET     | `/swagger-ui/index.html`       | Documentation Swagger          |

### Order-Service (`http://localhost:8056`)
| Méthode | URL                            | Description                            |
|---------|--------------------------------|----------------------------------------|
| POST    | `/api/orders`                  | Ajouter une commande                   |
| GET     | `/api/orders`                  | Récupérer toutes les commandes         |
| PUT     | `/api/orders/update/{id}`      | Modifier une commande existante        |
| DELETE  | `/api/orders/delete/{id}`      | Supprimer une commande par ID          |
| GET     | `/swagger-ui/index.html`       | Documentation Swagger                  |

### Gateway-Service (`http://localhost:8077`)
Routage vers :
- `/api/orders/**` → Order-Service
- `/api/products/**` → Product-Service

### Eureka Server (`http://localhost:6761`)
Interface de visualisation des microservices enregistrés dynamiquement.

## Sécurité

- Toutes les requêtes passent par l'API Gateway.
- Authentification JWT sur chaque requête.
- Seuls les utilisateurs authentifiés peuvent accéder aux endpoints REST protégés.
- Le filtre JWT valide les tokens pour autoriser ou refuser l’accès.

## Communication Interservices

- Order-Service communique avec Product-Service via RestTemplate.
- Résolution dynamique des services via Eureka avec `@LoadBalanced`.

## Démarrage rapide

### Prérequis
- Java 17+
- Maven 3.8+
- PostgreSQL 16+
- IDE (IntelliJ, VSCode…)
- Docker (optionnel)

### Exemple de configuration (`application.properties`)
```properties
spring.application.name=Order-Service
server.port=8056
spring.datasource.url=jdbc:postgresql://localhost:5432/OrderService
spring.datasource.username=postgres
spring.datasource.password=yourPassword
spring.jpa.hibernate.ddl-auto=update
spring.cloud.discovery.enabled=true

version anglaise

# Microservices for Order and Product Management

## Description
This project is a professional implementation of a distributed system based on a microservices architecture, designed to efficiently manage the complete sales cycle (orders and products). It showcases modern backend development best practices with Spring Boot, focusing on scalability, modularity, security (JWT), dynamic service discovery (Eureka), centralized routing (Gateway), and interservice communication (RestTemplate). It targets any company or technical team seeking to adopt a flexible and robust architecture as part of their business service digitalization strategy.

## Project Objective
The goal of this project is to implement a microservices architecture where the Order-Service retrieves product data from the Product-Service using RestTemplate, through dynamic interservice communication enabled by Eureka. All requests are secured via an API Gateway that uses JWT to authenticate each request.

## General Overview
This project implements a distributed microservices architecture to manage orders and products in a scalable, secure, and maintainable environment. It relies on the Spring Boot ecosystem and modern technologies to ensure robustness, smooth communication, service discovery, security, and proper documentation.

## Microservices Architecture

| Microservice    | Port | Description                                                             |
|------------------|------|-------------------------------------------------------------------------|
| Order-Service    | 8056 | Manages customer orders (CRUD operations, business logic).              |
| Product-Service  | 8040 | Manages product catalog (CRUD operations).                              |
| Gateway-Service  | 8077 | Central entry point – routing, filtering, and security using JWT.       |
| Eureka Server    | 6761 | Service discovery (dynamic registration and localization of services).  |
| Auth Service     | -    | JWT-based authentication and authorization (if separated).              |

## Technologies

| Technology           | Role                                                 |
|----------------------|------------------------------------------------------|
| Java 17+             | Main programming language                            |
| Spring Boot 3.4      | Core framework                                       |
| Spring Data JPA      | Persistence management                               |
| PostgreSQL           | Relational database                                  |
| Spring Cloud Gateway | Centralized API Gateway                              |
| Eureka Server        | Service registration and discovery                   |
| JWT                  | Endpoint security (authentication/authorization)    |
| RestTemplate         | HTTP communication between services                  |
| Swagger / OpenAPI    | Interactive REST API documentation                   |
| JUnit & Mockito      | Unit testing framework                               |
| Docker (coming soon) | Containerization and cloud deployment                |

## REST API Endpoints per Service

### Product-Service (`http://localhost:8040`)

| Method | URL                             | Description           |
|--------|----------------------------------|------------------------|
| POST   | `/api/product/save`             | Add a product          |
| GET    | `/api/product`                  | Get all products       |
| PUT    | `/api/products/update/{id}`     | Update a product       |
| DELETE | `/api/products/delete/{id}`     | Delete a product by ID |
| GET    | `/swagger-ui/index.html`        | Swagger documentation  |

### Order-Service (`http://localhost:8056`)

| Method | URL                             | Description                |
|--------|----------------------------------|-----------------------------|
| POST   | `/api/orders`                   | Add a new order             |
| GET    | `/api/orders`                   | Get all orders              |
| PUT    | `/api/orders/update/{id}`       | Update an existing order    |
| DELETE | `/api/orders/delete/{id}`       | Delete an order by ID       |
| GET    | `/swagger-ui/index.html`        | Swagger documentation       |

### Gateway-Service (`http://localhost:8077`)

Routing:
- `/api/orders/**` → Order-Service
- `/api/products/**` → Product-Service

### Eureka Server (`http://localhost:6761`)
Web interface to view all dynamically registered microservices.

## Security
- All requests go through the API Gateway.
- JWT authentication is enforced for every request.
- Only authenticated users can access protected REST endpoints.
- A JWT filter validates the token and grants or denies access accordingly.

## Interservice Communication
- Order-Service communicates with Product-Service using RestTemplate.
- Services are discovered dynamically through Eureka using `@LoadBalanced`.

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+
- PostgreSQL 16+
- IDE (IntelliJ, VSCode, Eclipse…)
- Docker (optional)

### Example Configuration (`application.properties`)

```properties
spring.application.name=Order-Service
server.port=8056
spring.datasource.url=jdbc:postgresql://localhost:5432/OrderService
spring.datasource.username=postgres
spring.datasource.password=yourPassword
spring.jpa.hibernate.ddl-auto=update
spring.cloud.discovery.enabled=true
