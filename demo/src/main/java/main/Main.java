package main;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.*;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;

import java.util.logging.Logger;
//import config.*;
//import services.*;
//import repositories.*;
//import model.*;
//import proxies.*;
@SpringBootApplication 
@Import(config.ProjectConfiguration.class)
@EnableJdbcRepositories(basePackages = "repositories")
public class Main {
    public static Logger logger = Logger.getLogger(Main.class.getName());
    public static void main (String[] args){
        logger.info(" Main method: Started");
        SpringApplication.run(Main.class, args);
    }
}
