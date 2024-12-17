# Step 1: Use a lightweight JDK 17 runtime
FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the runnable JAR file into the container
COPY /application/build/libs/application.jar /app.jar

# Expose the port your Spring Boot app runs on
EXPOSE 8090

# Force the 'prod' profile by setting an environment variable
ENV SPRING_PROFILES_ACTIVE=prod

# Run the application
#ENTRYPOINT ["java", "-jar", "/app.jar"]
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "/app.jar"]

