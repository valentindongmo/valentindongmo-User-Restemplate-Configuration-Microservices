# ----------------------
# Étape 1 : Build
# ----------------------
FROM maven:3.9.6-eclipse-temurin-17-alpine AS build

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests -B

# ----------------------
# Étape 2 : Runtime
# ----------------------
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

COPY --from=build /app/target/*.jar ./product-service.jar

EXPOSE 8091

ENTRYPOINT ["java", "-jar", "product-service.jar"]