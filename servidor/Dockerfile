FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY src/ServidorIngressos.java .
RUN mv ServidorIngressos.java ServidorIngresso.java && javac ServidorIngresso.java
EXPOSE 8080
CMD ["java", "ServidorIngresso"]                                                                                              