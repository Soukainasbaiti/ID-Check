package main.java.com.check.document;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class DocumentServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(DocumentServiceApplication.class, args);
        System.out.println("✅ Document Service démarré sur le port 8082");
        System.out.println("📚 Swagger: http://localhost:8082/swagger-ui.html");
    }
}