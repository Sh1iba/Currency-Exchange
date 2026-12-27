FROM --platform=$BUILDPLATFORM eclipse-temurin:21-jdk AS build

WORKDIR /app

COPY gradlew ./
COPY gradle ./gradle
COPY build.gradle.kts settings.gradle.kts ./

COPY src ./src

RUN chmod +x gradlew

RUN ./gradlew clean build --no-daemon


# Runtime stage
FROM tomcat:10.1-jre21-temurin AS runtime

WORKDIR /app

COPY --from=build /app/build/libs/ROOT.war /usr/local/tomcat/webapps/ROOT.war

COPY --from=build /app/src/main/resources/database.db ./src/main/resources/database.db

EXPOSE 8080

CMD ["catalina.sh", "run"]