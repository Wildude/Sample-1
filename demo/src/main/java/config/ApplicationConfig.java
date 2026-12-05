package config;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan({
    "controllers",
    "services",
    "repositories",
    "proxies"
})
public class ApplicationConfig {
    
}
