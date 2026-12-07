# Build context: project root (d:\banking-app)
# docker build -f discovery-service/Dockerfile .

# ── Build ─────────────────────────────────────────────────────────────────────
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# Cache dependencies before copying source
COPY pom.xml .
COPY discovery-service/pom.xml discovery-service/pom.xml
RUN mvn -pl discovery-service dependency:go-offline -q

COPY discovery-service/src discovery-service/src
RUN mvn -pl discovery-service package -DskipTests -q

# ── Runtime ───────────────────────────────────────────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /workspace/discovery-service/target/*.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "app.jar"]
