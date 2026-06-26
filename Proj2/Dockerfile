FROM maven:3.8.5-openjdk-17 AS builder
WORKDIR  /app
ADD pom.xml .
ADD src ./src
RUN mvn clean package

FROM openjdk:17.0.2-jdk
WORKDIR  /app
COPY --from=builder /app/target/proj2-1.0.jar /app/MyClassJar.jar
ENTRYPOINT ["java","-jar","MyClassJar.jar"]
