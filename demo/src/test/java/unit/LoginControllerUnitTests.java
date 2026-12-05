package unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.ui.Model;

import controllers.LoginController;
import main.LoginProcessor;

@ExtendWith (MockitoExtension.class)
public class LoginControllerUnitTests {
    // 1. Assumption
    @Mock 
    private Model model;
    //
    @Mock 
    private LoginProcessor loginProcessor;
    //
    @InjectMocks 
    private LoginController loginController;

    // Successful login test
    @Test 
    public void loginPostLoginSucceedsTest(){
        // mocking loginProcessor so that login attempts return true
        // i.e mock successful login
        given(loginProcessor.login()).willReturn(true);
        // 2. Execution
        String results = loginController.loginPost("username", "password", model);
        // make sure the returned value (results),
        // is the same as the expected value ("login.html")
        assertEquals("redirect:/main", results);
        // validate that the model has the attribute "message"
        // with value "redirect:/main" (successful login)
        verify(model).addAttribute("message", "Login success!");
    }
    // Login failed test
    @Test 
    public void loginPostLoginFailedTest(){
        // mocking loginProcessor so that login attempts return false
        // i.e mock failed login
        given(loginProcessor.login()).willReturn(false);
        // 2. Execution
        String results = loginController.loginPost("username", "password", model);
        // make sure the returned value (results),
        // is the same as the expected value ("login.html")
        assertEquals("login.html", results);
        // validate that the model has the attribute "message"
        // with value "Login failed!" (failed login)
        verify(model).addAttribute("message", "Login failed!");

    }


}
