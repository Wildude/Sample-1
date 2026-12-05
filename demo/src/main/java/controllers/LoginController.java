package controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import main.LoginProcessor;

@Controller
public class LoginController {
    // right way to add request-scoped bean
    private final LoginProcessor loginProcessor;
    public LoginController(LoginProcessor loginProcessor){
        this.loginProcessor = loginProcessor;
    }
    @GetMapping("/")
    public String loginGet() {
        return "login.html";
    }
    @PostMapping("/")
    public String loginPost(
        @RequestParam String username,
        @RequestParam String password,
        Model model
    ) {
        // wrong way to add request-scoped bean (not even considered bean here)
        // LoginProcessor loginProcessor = new LoginProcessor();        
        loginProcessor.setUsername(username);
        loginProcessor.setPassword(password);
        boolean loggedIn = loginProcessor.login();
        if (loggedIn){
            // for testing purpose only (next line only)
            model.addAttribute("message", "Login success!");    
            return "redirect:/main";
        } 
        model.addAttribute("message", "Login failed!");
        return "login.html";
    }
    
}