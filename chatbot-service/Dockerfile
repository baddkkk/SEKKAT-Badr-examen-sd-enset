# Build context: project root (d:\banking-app)
# docker build -f chatbot-service/Dockerfile .

# ── Build ─────────────────────────────────────────────────────────────────────
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace

COPY pom.xml .
COPY chatbot-service/pom.xml chatbot-service/pom.xml
RUN mvn -pl chatbot-service dependency:go-offline -q

COPY chatbot-service/src chatbot-service/src
RUN mvn -pl chatbot-service package -DskipTests -q

# ── Runtime ───────────────────────────────────────────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /workspace/chatbot-service/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]
