package com.example.demo;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
public class DemoController {
    @RequestMapping("/home/{color}")
    public String home(
        // @RequestParam sends optional data to the server
        // an important way to make request parameters optional is
        // @RequestParam(optional=true)
        // otherwise you get the HTTP status "400 bad request", 
        // since request parameters are mandatory
        // now you look up "localhost:8080/home?color=<color>&name=<name>"
        @PathVariable String color, 
        Model page){
        page.addAttribute("username", "Katy");
        page.addAttribute("color", color);
        return "home.html";
    }
}