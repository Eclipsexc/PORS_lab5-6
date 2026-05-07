FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
COPY shipment-service/pom.xml shipment-service/pom.xml
RUN chmod +x mvnw && ./mvnw -f shipment-service/pom.xml dependency:go-offline -q

COPY shipment-service/src shipment-service/src
RUN ./mvnw -f shipment-service/pom.xml package -DskipTests -q

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN apk add --no-cache curl
COPY --from=build /app/shipment-service/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
