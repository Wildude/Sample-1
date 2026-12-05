package services;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

@Service 
@SessionScope // a spring web-scope that lasts a whole HTTP session
public class LoggedUserManagementService {
    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}