package controllers2;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.logging.Logger;

import model.Payment;
import proxies.PaymentsProxy;

@RestController 
public class PaymentsController {
    private static Logger logger = Logger.getLogger(PaymentsController.class.getName());
    //private final PaymentsProxy paymentsProxy;

    // auto-wiring PaymentsProxy
    /*
    public PaymentsController(PaymentsProxy paymentsProxy) {
        this.paymentsProxy = paymentsProxy;
    }
    */
    // one way to do it
    ///*
    @PostMapping("/payment")
    public ResponseEntity <Payment> createPayment(
        @RequestHeader String requestId,
        @RequestBody Payment payment
    ){
        logger.info("Received request with ID " + requestId + 
            " ;Payment Amount: " + payment.getAmount());

        payment.setId(UUID.randomUUID().toString());
        return ResponseEntity
        .status(HttpStatus.OK)
        .header("requestId", requestId)
        .body(payment);
    }
    //*/
   /*
    @PostMapping("/payment")
    public Payment createPayment(
        @RequestBody Payment payment
    ){
        String requestId = UUID.randomUUID().toString();
        return paymentsProxy.createPayment(requestId, payment);
    }
    */
}
