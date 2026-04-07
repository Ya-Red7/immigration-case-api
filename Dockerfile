FROM gradle:8.11-jdk17 AS build
WORKDIR /home/gradle/src
COPY --chown=gradle:gradle . .

RUN gradle buildFatJar --no-daemon

FROM eclipse-temurin:17-jre-alpine
EXPOSE 8080
WORKDIR /app
COPY --from=build /home/gradle/src/build/libs/*-all.jar /app/immigration-api.jar
ENTRYPOINT ["java", "-Xmx300m", "-Xms128m", "-jar", "/app/immigration-api.jar"]