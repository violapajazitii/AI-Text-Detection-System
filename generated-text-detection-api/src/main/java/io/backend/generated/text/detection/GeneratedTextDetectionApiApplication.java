package io.backend.generated.text.detection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class GeneratedTextDetectionApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(GeneratedTextDetectionApiApplication.class, args);
    }
}
