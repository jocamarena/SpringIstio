FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy parent pom and all module poms (Maven validates entire structure)
COPY pom.xml .
COPY libs/common/pom.xml libs/common/pom.xml
COPY services/greeting-service/pom.xml services/greeting-service/pom.xml
COPY services/order-service/pom.xml services/order-service/pom.xml
COPY services/inventory-service/pom.xml services/inventory-service/pom.xml
COPY services/notification-service/pom.xml services/notification-service/pom.xml
COPY services/greeting-rest-template-client/pom.xml services/greeting-rest-template-client/pom.xml
COPY services/greeting-feign-client/pom.xml services/greeting-feign-client/pom.xml

# Download dependencies (cached layer)
RUN --mount=type=cache,target=/root/.m2 \
    mvn dependency:go-offline -pl services/greeting-rest-template-client -am -q || true

# Copy source code
COPY libs/common/src libs/common/src
COPY services/greeting-rest-template-client/src services/greeting-rest-template-client/src

# Build the application
RUN --mount=type=cache,target=/root/.m2 \
    mvn package -pl services/greeting-rest-template-client -am -DskipTests -q

FROM eclipse-temurin:21-jre
WORKDIR /app

# Run as non-root user
RUN groupadd --system appgroup && useradd --system --gid appgroup appuser

COPY --from=build /app/services/greeting-rest-template-client/target/*.jar app.jar
RUN chown appuser:appgroup app.jar

USER appuser
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
