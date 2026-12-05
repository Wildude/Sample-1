package integration;

import main.Main;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when; // for when()
import static org.mockito.Mockito.verify; // for verify()
//import static org.mockito.BDDMockito.given; // for given()

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import java.math.BigDecimal;

import repositories.AccountRepository;
import services.TransferService;
import model.Account;
@SpringBootTest(classes = Main.class)
public class TransferServiceSpringIntegrationTests {
    // 1. Assumption
    @MockitoBean 
    private AccountRepository accountRepository;
    @Autowired
    private TransferService transferService;
    // Spring integration test for TransferService.transferMoney()
    @Test
    public void transferServiceTransferAmountTest() {
        //
        Account sender = new Account();
        sender.setId(1);
        sender.setAmount(new BigDecimal(1000));
        //
        Account receiver = new Account();
        receiver.setId(2);
        receiver.setAmount(new BigDecimal(1000));
        // Mocking findByID(1) to return sender and (2) to return receiver
        when(accountRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(accountRepository.findById(2L)).thenReturn(Optional.of(receiver));
        // 2. Execution
        transferService.transferMoney(1L, 2L, new BigDecimal(100));
        // 3. Validation
        verify(accountRepository).changeAmount(1L, new BigDecimal(900));
        verify(accountRepository).changeAmount(2L, new BigDecimal(1100));
        
    }
}