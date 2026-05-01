FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
COPY routing-service/pom.xml routing-service/pom.xml
RUN chmod +x mvnw && ./mvnw -f routing-service/pom.xml dependency:go-offline -q

COPY routing-service/src routing-service/src
RUN ./mvnw -f routing-service/pom.xml package -DskipTests -q

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN apk add --no-cache curl
COPY --from=build /app/routing-service/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]
