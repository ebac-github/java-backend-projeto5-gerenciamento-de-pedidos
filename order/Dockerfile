FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY . .

RUN ./mvnw dependency:go-offline

COPY src src

RUN ./mvnw clean package -DskipTests

EXPOSE 8081

RUN mv target/*.jar app.jar

CMD ["java", "-jar", "app.jar"]