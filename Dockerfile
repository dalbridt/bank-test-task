 # build
 FROM maven:3.9.6-eclipse-temurin-21 AS build
 WORKDIR /app
 COPY . .
 RUN mvn clean package -DskipTests -Pdev

 # final
 FROM eclipse-temurin:21-jdk
 WORKDIR /app
 COPY --from=build /app/target/BANK_REST-0.0.1.jar app.jar
 ENTRYPOINT ["java", "-jar", "app.jar"]