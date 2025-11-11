FROM gradle:8.7.0-jdk17-jammy AS build
COPY  . /app
WORKDIR /app
RUN ./gradlew bootJar

FROM amazoncorretto:17-alpine
EXPOSE 8080
RUN mkdir /app
COPY --from=build /app/build/libs/observability.jar /app/observability.jar
COPY newrelic/newrelic.jar /app/newrelic.jar
COPY newrelic/newrelic.yml /app/newrelic.yml

ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=production","-javaagent:/app/newrelic.jar","/app/observability.jar"]

#// INFRA image
#FROM newrelic/infrastructure:latest
#ADD newrelic-infra.yml /etc/newrelic-infra.yml
# java -jar -Dspring.profiles.active=production -javaagent:./newrelic/newrelic.jar ./build/libs/observability.jar
#// how to run the image of infra
#docker build -t YOUR-INFRASTRUCTURE-IMAGE-NAME .
#
#// how to run the container
#docker run \
#-d \
#--name newrelic-infra \
#--network=host \
#--cap-add=SYS_PTRACE \
#--privileged \
#--pid=host \
#-v "/:/host:ro" \
#-v "/var/run/docker.sock:/var/run/docker.sock" \
#YOUR-INFRASTRUCTURE-IMAGE-NAME