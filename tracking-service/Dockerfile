FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
COPY tracking-service/pom.xml tracking-service/pom.xml
RUN chmod +x mvnw && ./mvnw -f tracking-service/pom.xml dependency:go-offline -q

COPY tracking-service/src tracking-service/src
RUN ./mvnw -f tracking-service/pom.xml package -DskipTests -q

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN apk add --no-cache curl
COPY --from=build /app/tracking-service/target/*.jar app.jar
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "app.jar"]
