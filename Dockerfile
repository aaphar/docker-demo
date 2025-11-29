# 1) Base image (JRE)
FROM eclipse-temurin:21-jre-alpine

# 2) Workdir inside the image FS
WORKDIR /app

# 3) Copy JAR into the image
COPY target/lesson13-0.0.1-SNAPSHOT.jar app.jar

# 4) Run the JAR when container starts
ENTRYPOINT ["java", "-jar", "app.jar"]