package controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;


@RestController 
public class HelloController {
    @GetMapping("/hello")
    // @RequestBody // would be used if this class was only a @Controller
    // but since it is a @RestController, all actions/methods are REST endpoints
    public String hello(){
        return "Hello!";
    }
    @GetMapping("/ciao")
    public String ciao(){
        return "Ciao!";
    }
    
}
