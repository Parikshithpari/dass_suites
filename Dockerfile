FROM openjdk:17
WORKDIR /app
COPY target/Dass-Suites-0.0.1-SNAPSHOT.jar /app/Dass-Suites.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "Dass-Suites.jar"]