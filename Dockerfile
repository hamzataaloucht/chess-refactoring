# Builds the game and runs all tests in a clean container, then keeps only the jar.
#   docker build -t chess-refactoring .
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B verify

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/chess-refactoring-1.0.jar chess.jar
# The game has a window, so the container needs a display (see the README)
CMD ["java", "-jar", "chess.jar"]
