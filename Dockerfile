FROM eclipse-temurin:17-jre

COPY splivo-bootstrap/target/splivo.jar splivo.jar

EXPOSE 8080

CMD ["java", "-jar", "splivo.jar"]

