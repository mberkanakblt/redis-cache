# Build stage
FROM gradle:8.5-jdk17 AS build
WORKDIR /app

# Önce dependency cache için
COPY build.gradle* settings.gradle* ./
COPY gradle ./gradle
RUN gradle build --no-daemon || true

# Kaynak kodu kopyala
COPY src ./src

# Uygulamayı build et
RUN gradle clean build -x test --no-daemon

# Run stage
FROM openjdk:17-jdk-slim
WORKDIR /app
EXPOSE 8088

COPY --from=build /app/build/libs/*.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]