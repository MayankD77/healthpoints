# Build stage
# Stage 1: Build application using Maven + JDK 21
FROM maven:3.9-eclipse-temurin-21 AS build

# 2. Set working directory
WORKDIR /app

# 3. Copy application JAR & download dependencies in advance
# It reuses the previous cached dependency layer if pom.xml hasn't changed
COPY pom.xml .
RUN mvn dependency:go-offline

# 4. Copy application files & package the app into jar
COPY src ./src
RUN mvn clean package -DskipTests

# Runtime stage
# 1. Choose Java runtime
FROM eclipse-temurin-21-jre

# 2. Set working directory again
# The second stage doesn't automatically inherit the first stage's filesystem.
WORKDIR /app

# 3. Use the jar created during build stage to run the app from it
COPY --from=build /app/target/*.jar hp.jar

# 4. Expose the application to a port
EXPOSE 9000

# 5. Start the application
# Whenever someone starts a container from this image, execute this command to start the application.
ENTRYPOINT ["java", "-jar", "hp.jar"]

#Docker file creation guide:
# F → W → C → E → E
#A simple learning mnemonic
#1. FROM – Which base image?
#2. WORKDIR – Where will I work?
#3. COPY – What files do I need?
#4. EXPOSE – Which application port?
#5. ENTRYPOINT – What should start?


