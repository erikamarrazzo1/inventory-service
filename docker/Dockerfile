FROM maven:3.8.5-openjdk-17 AS build

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src /app/src

RUN mvn clean package -Dspring.profiles.active=dev

FROM openjdk:17

WORKDIR /app

COPY --from=build /app/target/inventory-service-0.0.1-SNAPSHOT.jar inventory-service.jar

ENV SPRING_PROFILES_ACTIVE=dev

ENTRYPOINT ["java", "-jar", "inventory-service.jar", "--spring.profiles.active=${SPRING_PROFILES_ACTIVE}"]

EXPOSE 8081
