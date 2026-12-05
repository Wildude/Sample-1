package main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import(config.ProjectConfig1.class)
public class MainWeb {
    public static void main(String[] args) {
        SpringApplication.run(MainWeb.class, args);
    }
}
