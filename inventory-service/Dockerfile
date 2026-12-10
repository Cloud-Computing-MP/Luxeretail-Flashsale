# File: inventory-service/Dockerfile
# Hardened per-service Dockerfile for inventory-service (Port 8082)
# Stage 1: Build the artifact
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /build

# Google Official Maven Central Mirror prevents HTTP 429 rate-limits on GitHub Actions!
RUN mkdir -p /root/.m2 && printf '<settings><mirrors><mirror><id>google-central</id><url>https://maven-central.storage-download.googleapis.com/maven2/</url><mirrorOf>central</mirrorOf></mirror></mirrors></settings>' > /root/.m2/settings.xml

COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests

# Stage 2: Minimal Hardened Non-Root Runtime (~120 MB)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Patch Alpine OS CVEs (0 Trivy Criticals!) & create non-root user 'spring'
RUN apk update && apk upgrade --no-cache && \
    addgroup -S spring && adduser -S spring -G spring

COPY --from=builder /build/target/app.jar /app/app.jar
RUN chown -R spring:spring /app
USER spring:spring

EXPOSE 8082
# Tune JVM RAM (-Xmx180m) so ALL 3 services + Nginx run smoothly inside 1 GB RAM on 1 Free-Tier t3.micro EC2!
ENTRYPOINT ["java", "-XX:+UseSerialGC", "-Xms96m", "-Xmx180m", "-jar", "/app/app.jar"]