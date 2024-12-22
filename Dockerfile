# Step 1: Use a lightweight JDK 17 runtime
FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the runnable JAR file into the container
COPY /application/build/libs/application.jar /app.jar

# Expose the port your Spring Boot app runs on
EXPOSE 443

# Force the 'prod' profile by setting an environment variable
ENV SPRING_PROFILES_ACTIVE=prod

# Run the application with the SSL configuration
ENTRYPOINT ["java",
            "-Dspring.profiles.active=prod",
            "-Dserver.ssl.key-store=classpath:keystore.p12",
            "-Dserver.ssl.key-store-password=hamed1234",
            "-Dserver.ssl.key-store-type=PKCS12",
            "-jar", "/app.jar"]
