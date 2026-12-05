package main;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import services.LoggedUserManagementService;
import services.LoginCountService;

@Component
@RequestScope // means it's created and used per http request (it's destroyed once request is over)
public class LoginProcessor {
    // session scoped attribute
    private final LoggedUserManagementService loggedUserManagementService;
    // application scoped attribute
    private final LoginCountService loginCountService;

    private String username;
    private String password;

    // we autowired the LoggedUserManagementService bean
    // and the LoginCountService bean
    public LoginProcessor(LoggedUserManagementService loggedUserManagementService, 
        LoginCountService loginCountService
    ){
        this.loggedUserManagementService = loggedUserManagementService;
        this.loginCountService = loginCountService;
    }

    public boolean login() {
        // incremented for each "attempt"
        loginCountService.increment();
        
        String username = this.getUsername();
        String password = this.getPassword();
        boolean loginResult = false;
        if ("natalie".equals(username) && "password".equals(password)) {
            loginResult = true;
            loggedUserManagementService.setUsername(username);
        }
        return loginResult;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
}