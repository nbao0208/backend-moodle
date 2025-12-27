#jdk to use
FROM openjdk:17-ea-alpine

#Create root directory where the built file was in
WORKDIR /app

#Copy the built file to container directory
COPY target/moodle-backend-0.0.1-SNAPSHOT.jar /app/moodle.jar

#Port to running on
EXPOSE 8080

#Command for the container run when it's start
CMD ["java", "-jar", "/app/moodle.jar"]