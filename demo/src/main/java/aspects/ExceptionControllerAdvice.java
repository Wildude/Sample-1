package aspects;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import Exceptions.NotEnoughMoneyException;
import model.ErrorDetails;
// this is an aspect that intercepts exceptions thrown by controllers' actions
@RestControllerAdvice 
public class ExceptionControllerAdvice {
    // when such exception is thrown, execute the aspect logic provided
    @ExceptionHandler (NotEnoughMoneyException.class) 
    public ResponseEntity<ErrorDetails> exceptionNotEnoughMoneyHandler() {
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setMessage("Not Enough money to make the payment.");
        return ResponseEntity
        .badRequest()
        .body(errorDetails);
    }
    
}
