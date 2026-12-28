# Parte 1: montar o projeto
FROM maven:3.9-eclipse-temurin-21 AS montagem
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Parte 2: ligar o servidor
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=montagem /app/target/*.jar app.jar
CMD ["java", "-jar", "app.jar"]