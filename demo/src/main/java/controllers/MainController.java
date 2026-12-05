package controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import services.LoggedUserManagementService;
import services.LoginCountService;

@Controller 
public class MainController {
    // session scoped
    private final LoggedUserManagementService loggedUserManagementService;
    // application scoped
    private final LoginCountService loginCountService;
    // autowired both beans
    public MainController(LoggedUserManagementService loggedUserManagementService,
        LoginCountService loginCountService
    ) {
        this.loggedUserManagementService = loggedUserManagementService;
        this.loginCountService = loginCountService;
    }
    @GetMapping("/main")
    public String home(
        @RequestParam (required = false) String logout,
        Model model
    ) {
        if (logout != null){
            loggedUserManagementService.setUsername(null);
        }
        String username = loggedUserManagementService.getUsername();
        Integer count = loginCountService.getCount();
        if (username == null) {
            return "redirect:/";
        }
        model.addAttribute("username", username);
        model.addAttribute("loginCount", count);
        return "main.html";
    }
}