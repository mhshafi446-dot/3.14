# Build the executable Spring Boot JAR.
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn --batch-mode --no-transfer-progress -DskipTests package

# Run it on a smaller Java runtime image.
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN mkdir -p /app/data
COPY --from=build /workspace/target/314.jar /app/314.jar
EXPOSE 8080
ENV PORT=8080 DATA_DIR=/app/data
ENTRYPOINT ["java", "-jar", "/app/314.jar"]
