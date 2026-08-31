FROM eclipse-temurin:25

WORKDIR /root

COPY ./target/*.jar /root/k8sservice.jar

CMD ["java", "-Dspring.profiles.active=kubernetes", "-jar", "k8sservice.jar"]