# Multi-stage build for Spring Boot Backend
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests -B

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN addgroup -S app && adduser -S -G app -u 10001 app
COPY --from=builder --chown=app:app /app/target/*.jar app.jar
# Run as an unprivileged user
USER 10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
