package controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

import services.PaymentService;
import model.PaymentDetails;
//import model.ErrorDetails;
//import Exceptions.NotEnoughMoneyException;

@RestController 
public class PaymentController {
    private static Logger logger = Logger.getLogger(PaymentController.class.getName());
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }
    @PostMapping("/payment")
    public ResponseEntity<PaymentDetails> makePayment(
        @RequestBody PaymentDetails paymentDetails
    ){
        // not needed due to RestControllerAdvice aspect implementation somewhere
        /*
        try {
            PaymentDetails paymentDetails = paymentService.processPayment();
            return ResponseEntity
            .status(HttpStatus.ACCEPTED)
            .body(paymentDetails);
        } catch (NotEnoughMoneyException e) {
            ErrorDetails errorDetails = new ErrorDetails();
            errorDetails.setMessage("Not enough Money to make the payment.");
            return ResponseEntity
            .badRequest()
            .body(errorDetails);
        }
        */
       logger.info(" Received payment " + paymentDetails.getAmount());
       return ResponseEntity
       .status(HttpStatus.ACCEPTED)
       .body(paymentDetails);
    }
}
