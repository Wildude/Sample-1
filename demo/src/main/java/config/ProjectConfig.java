package config;
import org.springframework.context.annotation.*;
//import org.springframework.beans.factory.annotation.Qualifier;
import main.*;

@Configuration
@ComponentScan(basePackages = "main") // for stereotype annotations
public class ProjectConfig{
    @Bean
    // @Primary // for primary bean selection (default)
    public Parrot parrot(){
        var p = new Parrot("Judy");
        return p;
    }
    @Bean
    public Parrot parrot1() {
        var p = new Parrot("Mimi");
        return p;
    }
    @Bean(value = "Kiki")
    public Parrot parrot2() {
        var p = new Parrot("Kiki");
        return p;
    }  
    /*
    @Bean 
    
    public Person person(Parrot parrot){ 
        Person p = new Person("Ellis");
        p.setParrot(parrot);
        return p;
    }
    */
    // /*@Qualifier("parrot1")*/ // used as access modifier on Parrot parameter
    // // explicitly specifies which bean to inject when multiple beans of the same type exist
    @Bean 
    Integer ten() {
        return 10;
    }
    @Bean
    String name() {
        return "John";
    }
}