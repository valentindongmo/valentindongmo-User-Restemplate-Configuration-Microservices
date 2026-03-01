# ----------------------
# Étape 1 : Build
# ----------------------
FROM maven:3.9.6-eclipse-temurin-17-alpine AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# ----------------------
# Étape 2 : Runtime
# ----------------------
FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY --from=build /app/target/*.jar ./order-service.jar

# Exposer le port du service
EXPOSE 8092

ENTRYPOINT ["java", "-jar", "order-service.jar"]