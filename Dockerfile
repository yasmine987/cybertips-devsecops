FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

RUN addgroup -S cybergroup && \
    adduser -S cyberuser -G cybergroup

COPY --chown=cyberuser:cybergroup target/cybertips-0.0.1-SNAPSHOT.jar app.jar

USER cyberuser

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]