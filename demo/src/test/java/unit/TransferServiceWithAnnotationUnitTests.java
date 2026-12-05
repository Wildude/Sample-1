package unit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Exceptions.AccountNotFoundException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.util.Optional;
import java.math.BigDecimal;

import repositories.AccountRepository;
import services.TransferService;
import model.Account;

@ExtendWith (MockitoExtension.class)
public class TransferServiceWithAnnotationUnitTests {
    // 1. Assumption
    @Mock 
    private AccountRepository accountRepository;
    //
    @InjectMocks 
    private TransferService transferService;
    //
    @Test 
    public void moneyTransferHappyFlow() {
        //
        Account sender = new Account();
        sender.setId(1);
        sender.setAmount(new BigDecimal(1000));
        //
        Account destination = new Account();
        destination.setId(2);
        destination.setAmount(new BigDecimal(1000));
        // Mocking the behavior of the mock object
        // so findById(1) returns sender and (2) returns destination
        given(accountRepository.findById(sender.getId())).willReturn(Optional.of(sender));
        given(accountRepository.findById(destination.getId())).willReturn(Optional.of(destination));
        // 2. Execution
        transferService.transferMoney(sender.getId(), destination.getId(), new BigDecimal(100));
        // 3. Validation
        verify(accountRepository).changeAmount(sender.getId(), new BigDecimal(900));
        verify(accountRepository).changeAmount(destination.getId(), new BigDecimal(1100));

    }
    // Exception flow test
    // uses assertThrows(Exception type, method)
    // verifies that no modification occurs to neither accounts
    @Test
    public void moneyTransferDestinationAccountNotFoundFlow() {
        //
        Account sender = new Account();
        sender.setId(1);
        sender.setAmount(new BigDecimal(1000));
        //
        // Mocking the behavior of the mock object
        // so findById(1) returns sender and (2) returns nothing to imitate AccountNotFoundException
        given(accountRepository.findById(sender.getId())).willReturn(Optional.of(sender));
        given(accountRepository.findById(2L)).willReturn(Optional.empty());
        // 2. Execution 
        // (uses assertThrows() to call the tested method and validate that it throws the exception type)
        assertThrows(AccountNotFoundException.class, () -> transferService.transferMoney(sender.getId(), 2L, new BigDecimal(100)));
        // 3. Validation
        // makes sure changeAmount() is not called at all
        verify(accountRepository, never()).changeAmount(anyLong(), any());
    }
}
