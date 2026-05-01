FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
COPY warehouse-service/pom.xml warehouse-service/pom.xml
RUN chmod +x mvnw && ./mvnw -f warehouse-service/pom.xml dependency:go-offline -q

COPY warehouse-service/src warehouse-service/src
RUN ./mvnw -f warehouse-service/pom.xml package -DskipTests -q

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN apk add --no-cache curl
COPY --from=build /app/warehouse-service/target/*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
