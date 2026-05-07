FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
COPY versioning/pom.xml versioning/pom.xml
RUN chmod +x mvnw && ./mvnw -f versioning/pom.xml dependency:go-offline -q

COPY versioning/src versioning/src
RUN ./mvnw -f versioning/pom.xml package -DskipTests -q

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/versioning/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
