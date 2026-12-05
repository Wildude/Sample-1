/* Unit test 1:
 * unit tests have 3 steps:
 * 1. Assumption
 * define values for the parameters and create mocks for the dependencies.
 * the mocks will behave in a desired way.
 * ex: their functions will return a desired value for some parameters
 * 2. Execution
 * run the tested method.
 * 3. Validation
 * validate the results from the method execution.
 * tells the test logic what should happen when the method executes.
 *
 */



package unit;

import static org.mockito.Mockito.mock; // for mock()
import static org.mockito.Mockito.verify; // for verify()
import static org.mockito.BDDMockito.given; // for given()


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import repositories.AccountRepository;
import services.TransferService;
import model.Account;

public class TransferServiceUnitTests {
    @Test
    @DisplayName ("Test the amount is transferred from one account to another with no exception")
    public void moneyTransferHappyFlow() {
        // 1. Assumption
        // creating mocks for the dependency AccountRepository
        AccountRepository accountRepository = mock(AccountRepository.class);
        TransferService transferService = new TransferService(accountRepository);
        // defining values for the tested method parameters
        Account sender = new Account();
        sender.setId(1);
        sender.setAmount(new BigDecimal(1000));
        //
        Account destination = new Account();
        destination.setId(2);
        destination.setAmount(new BigDecimal(1000));
        // controlling the behavior of the mock object
        // in such way that when given(funcname()) is called
        // it will return, willReturn(value)
        given(accountRepository.findById(sender.getId())).willReturn(Optional.of(sender));
        given(accountRepository.findById(destination.getId())).willReturn(Optional.of(destination));
        // 2. Execution 
        transferService.transferMoney(sender.getId(),destination.getId(), new BigDecimal(100));
        // 3. Validation
        verify(accountRepository).changeAmount(1, new BigDecimal(900));
        verify(accountRepository).changeAmount(2, new BigDecimal(1100));
        
    }
}