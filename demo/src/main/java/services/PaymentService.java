package services;

import org.springframework.stereotype.Service;

import model.PaymentDetails;
import Exceptions.NotEnoughMoneyException;
@Service 
public class PaymentService {
    public PaymentDetails processPayment() {
        throw new NotEnoughMoneyException();
    }
}
