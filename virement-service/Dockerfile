# Build context: project root (d:\banking-app)
# docker build -f virement-service/Dockerfile .

# ── Build ─────────────────────────────────────────────────────────────────────
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace

COPY pom.xml .
COPY virement-service/pom.xml virement-service/pom.xml
RUN mvn -pl virement-service dependency:go-offline -q

COPY virement-service/src virement-service/src
RUN mvn -pl virement-service package -DskipTests -q

# ── Runtime ───────────────────────────────────────────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /workspace/virement-service/target/*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
