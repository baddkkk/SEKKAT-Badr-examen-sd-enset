# Build context: beneficiary-service directory
# docker build beneficiary-service/

# ── Build ─────────────────────────────────────────────────────────────────────
FROM gradle:8.11-jdk21 AS build
WORKDIR /workspace

# Cache Gradle dependencies before copying source
COPY build.gradle settings.gradle ./
RUN gradle dependencies -q --no-daemon || true

COPY src ./src
RUN gradle bootJar -x test --no-daemon -q

# ── Runtime ───────────────────────────────────────────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /workspace/build/libs/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
