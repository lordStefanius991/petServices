FROM eclipse-temurin:17-jre as runtime

WORKDIR /app
ARG JAR=target/pet-app-0.0.1-SNAPSHOT.jar
COPY ${JAR} app.jar

ENV SPRING_PROFILES_ACTIVE=postgres
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
