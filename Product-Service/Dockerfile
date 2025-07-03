# Utiliser une image Java légère
FROM openjdk:17-jdk-slim

# Copier le jar construit
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Commande pour lancer l'application
ENTRYPOINT ["java", "-jar", "/app.jar"]
