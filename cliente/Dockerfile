FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY src/ClienteIngresso.java .
RUN javac ClienteIngresso.java
CMD ["sh", "-c", "sleep 3 && java ClienteIngresso"]