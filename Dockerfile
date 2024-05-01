FROM amazoncorretto:17.0.7-alpine
EXPOSE 8080
RUN mkdir /app
COPY --chown=1000:1000 ./build/libs/*.jar /app/vietlott-prediction.jar
ENTRYPOINT ["java", "-jar", "/app/vietlott-prediction.jar"]