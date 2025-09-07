# Étape 1 : Build avec Maven et JDK 21
FROM maven:3.9.6-eclipse-temurin-21 AS builder
WORKDIR /app

# Copier uniquement le pom.xml et télécharger les dépendances
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code source et compiler
COPY src ./src
RUN mvn clean package -DskipTests

# Étape 2 : Image finale avec JRE 21
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copier le jar généré depuis l'étape builder
COPY --from=builder /app/target/*.jar app.jar

# Exposer le port Spring Boot
EXPOSE 8080

# Lancer l'application
ENTRYPOINT ["java","-jar","/app/app.jar"]
