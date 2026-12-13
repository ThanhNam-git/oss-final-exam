# Project 3: Java + MySQL – build nhiều giai đoạn (multi-stage)
# Giai đoạn 1: dùng Maven để biên dịch và đóng gói jar
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /src
COPY pom.xml .
RUN mvn -q dependency:go-offline
COPY src ./src
RUN mvn -q package -DskipTests

# Giai đoạn 2: chỉ giữ JRE + file jar -> image nhỏ gọn
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /src/target/app-jar-with-dependencies.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
