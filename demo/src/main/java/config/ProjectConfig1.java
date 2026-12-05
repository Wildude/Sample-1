package config;

import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

//import org.springframework.context.annotation.Bean;


@Configuration
@ComponentScan(
    basePackages = {"proxies", "controllers2"}
)
@EnableFeignClients  (
    basePackages = "proxies"
)
public class ProjectConfig1 {
  
}
