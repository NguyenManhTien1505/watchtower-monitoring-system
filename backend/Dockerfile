
# Sử dụng Java 21 Runtime
FROM eclipse-temurin:21-jre

# Tạo thư mục làm việc
WORKDIR /app

# Copy file JAR vào Container
COPY target/*.jar app.jar

# Công bố cổng ứng dụng
EXPOSE 8080

# Khởi chạy Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]
