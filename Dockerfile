FROM eclipse-temurin:25-jdk AS builder
WORKDIR /workspace


COPY gradlew ./
COPY gradle ./gradle
COPY settings.gradle build.gradle ./

COPY gateway ./gateway
RUN chmod +x ./gradlew && ./gradlew dependencies --no-daemon || true
COPY src ./src
RUN ./gradlew clean bootJar --no-daemon -x test

FROM eclipse-temurin:25-jre
WORKDIR /app


RUN groupadd --system spring && useradd --system --gid spring spring

COPY --from=builder /workspace/build/libs/*.jar app.jar
RUN chown spring:spring app.jar
USER spring

EXPOSE 8080

ENV JAVA_OPTS="-XX:MaxRAMPercentage=75 -XX:+ExitOnOutOfMemoryError"

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]
