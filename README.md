Projet Microservices de Gestion des Commandes et Produits
Présentation Générale
Ce projet implémente une architecture microservices complète pour la gestion des ventes, composée de plusieurs microservices indépendants et communicants. Il met en œuvre un système robuste, scalable et sécurisé basé sur les technologies modernes de l’écosystème Spring Boot.

L’architecture comprend notamment :

Order-Service : microservice de gestion des commandes, responsable de la logique métier autour des commandes clients.

Product-Service : microservice dédié à la gestion du catalogue produits.

API Gateway : point d’entrée unique pour toutes les requêtes, permettant le routage, la sécurisation et la gestion centralisée des API.

Service de découverte Eureka : pour l’enregistrement et la découverte dynamique des microservices.

Service d’authentification JWT : sécurise chaque requête via un token JWT pour assurer l’intégrité et l’authentification des utilisateurs.

Les microservices communiquent entre eux principalement via RestTemplate, permettant à order-service de récupérer dynamiquement des données produits depuis product-service.

Fonctionnalités clés
Gestion complète du cycle de vie des commandes et produits (CRUD).

Découverte automatique des services avec Eureka pour une architecture résiliente.

Routage des requêtes via API Gateway avec gestion fine des accès.

Sécurisation des endpoints avec authentification et autorisation basée sur JWT.

Communication inter-microservices via RestTemplate, assurant un couplage faible.

Gestion centralisée des exceptions avec réponses HTTP claires et normalisées.

Documentation API interactive générée avec Swagger / OpenAPI.

Tests unitaires et d’intégration garantissant la fiabilité du système.

Prêt pour conteneurisation Docker et déploiement cloud.

Technologies utilisées
Technologie	Description
Java 17+	Langage principal
Spring Boot 3.4	Framework applicatif principal
Spring Data JPA	Gestion et abstraction de la base de données
PostgreSQL	Système de gestion de base de données relationnelle
Eureka	Service discovery et enregistrement dynamique
Spring Cloud Gateway	API Gateway pour routage, filtrage et sécurité
JWT	Authentification et autorisation sécurisée
RestTemplate	Client REST pour communication inter-microservices
Swagger / OpenAPI	Documentation interactive des API
JUnit & Mockito	Tests unitaires et mocks
Maven	Gestionnaire de build et dépendances

Architecture
Order-Service expose des endpoints REST pour gérer les commandes.

Il utilise RestTemplate pour appeler dynamiquement product-service et récupérer les informations produits.

Tous les services sont enregistrés auprès de Eureka, facilitant leur découverte automatique et la résilience du système.

Le Gateway centralise toutes les requêtes externes, les route vers les microservices adéquats, et gère la sécurité via JWT.

Une couche de gestion centralisée des erreurs assure des réponses homogènes et professionnelles.

Démarrage rapide
Prérequis
Java JDK 17 ou supérieur

Maven 3.8+

PostgreSQL 16+

IDE (IntelliJ, Eclipse, VSCode, etc.)

Docker (optionnel pour la conteneurisation)

Installation et exécution
Cloner le projet :

bash
Copier
Modifier
git clone https://gitlab.com/community_dev/your-microservices-project.git
cd order-service
Configurer la connexion à la base dans application.properties :

properties
Copier
Modifier
spring.application.name=Order-Service
server.port=8050
spring.datasource.url=jdbc:postgresql://localhost:5432/OrderService
spring.datasource.username=yourUsername
spring.datasource.password=yourPassword
spring.jpa.hibernate.ddl-auto=update
spring.cloud.discovery.enabled=true
faire pareil pour le service de Product
Lancer Eureka Server, Gateway, JWT Service (si séparé), Product-Service avant Order-Service.

Démarrer Order-Service :

bash
Copier
Modifier
mvn clean install
mvn spring-boot:run
Accéder à la documentation Swagger via le Gateway :

bash
Copier
Modifier
http://localhost:8761 pour eureka
http://localhost:8077 pour le gateway
http://localhost:8056/swagger-ui/index.html# pour acceder a order-service
http://localhost:8040/swagger-ui/index.html# pour acceder a product-service
Communication entre microservices
Order-Service utilise RestTemplate pour appeler l’endpoint produit du Product-Service, grâce à l’enregistrement dynamique via Eureka, garantissant que les appels REST ciblent les instances actives et disponibles.

Sécurité
Toutes les requêtes passent par le Gateway qui valide le token JWT pour authentifier et autoriser les utilisateurs, protégeant ainsi l’ensemble des microservices backend.

Tests
Tests unitaires avec JUnit et Mockito en cour.

Tests d’intégration via Spring Boot Test en cour.

Lancer les tests avec :

bash
Copier
Modifier
mvn test
Évolutions prévues
Migration de la communication RestTemplate vers OpenFeign pour une meilleure simplicité et robustesse.

Ajout de circuit breakers avec Resilience4j pour la tolérance aux pannes.

Conteneurisation Docker complète avec orchestration Kubernetes.

Monitoring avancé via Prometheus et Grafana.

Auteur
Dongmo Robinson Valentin
Développeur Java | Microservices | Ingénieur Logiciel