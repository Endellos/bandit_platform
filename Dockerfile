## Step 1: Use a lightweight JDK 17 runtime
#FROM eclipse-temurin:17-jdk-jammy
#
## Set the working directory inside the container
#WORKDIR /app
#
## Copy the runnable JAR file into the container
#COPY /application/build/libs/application.jar /app.jar
#
## Expose the port your Spring Boot app runs on
#EXPOSE 443
#
## Force the 'prod' profile by setting an environment variable
#ENV SPRING_PROFILES_ACTIVE=prod
#
## Run the application
##ENTRYPOINT ["java", "-jar", "/app.jar"]
#ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "/app.jar"]
#


# Step 1: Use a lightweight JDK 17 runtime
FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the runnable JAR file into the container
COPY /application/build/libs/application.jar /app.jar

# Copy the truststore into the container
COPY keycloak-truststore.jks /app/config/keycloak-truststore.jks

# Expose the port your Spring Boot app runs on
EXPOSE 443

# Force the 'prod' profile by setting an environment variable
ENV SPRING_PROFILES_ACTIVE=prod

# Add environment variables for trust store configuration
ENV TRUST_STORE_PATH=/app/config/keycloak-truststore.jks
ENV TRUST_STORE_PASSWORD=changeit

# Run the application with the trust store configuration
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-Djavax.net.ssl.trustStore=${TRUST_STORE_PATH}", "-Djavax.net.ssl.trustStorePassword=${TRUST_STORE_PASSWORD}", "-jar", "/app.jar"]
