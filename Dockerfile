FROM public.ecr.aws/docker/library/eclipse-temurin:21-jre-alpine

WORKDIR /usr/share/app

COPY target/*.jar app.jar
COPY opentelemetry-javaagent.jar /usr/share/app/opentelemetry-javaagent.jar

EXPOSE 8080

CMD [ "java", "-javaagent:/usr/share/app/opentelemetry-javaagent.jar", "-jar", "app.jar" ]