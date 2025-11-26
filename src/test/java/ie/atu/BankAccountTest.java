package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class BankAccountTest {

    BankAccount account;

    @BeforeEach
    void setup(){
        account= new BankAccount("ACC12345","Paul", 100);
    }
@Test
    void constructorInitialisation(){
        account= new BankAccount("ACC12345","Paul", 200);
        assertEquals("ACC12345", account.getAccNO());
        assertEquals("Paul", account.getName());
        assertEquals(200, account.getBalance());
    }

    @Test
    void constructorNegativeInitialisation(){
        Exception ex=assertThrows(IllegalArgumentException.class, ()->new BankAccount("ACC12345", "Paul", -100));
        assertEquals("Balance must be greater than 0", ex.getMessage());
    }
    @Test
    void depositNegativeInitialisation(){
        Exception ex=assertThrows(IllegalArgumentException.class, ()->account.deposit(100,-10));
        assertEquals("Balance decreased", ex.getMessage());
    }
    @Test
    void depositInitialisation(){
        Exception ex=assertThrows(IllegalArgumentException.class, ()->account.deposit(100,10));
        assertEquals("Balance increased", ex.getMessage());
    }
    @Test
    void withdrawNegativeInitialisation(){
        Exception ex=assertThrows(IllegalArgumentException.class, ()->account.withdraw(100,-10));
        assertEquals("Cannot withdraw negative values or zero", ex.getMessage());
    }

    @Test
    void withdrawInitialisation(){
        Exception ex=assertThrows(IllegalArgumentException.class, ()->account.withdraw(100,10));
        assertEquals("Balance decreased", ex.getMessage());
    }
    @Test
    void withdrawTooMuchInitialisation(){
        Exception ex=assertThrows(IllegalArgumentException.class, ()->account.withdraw(100,1000));
        assertEquals("Cannot withdraw more than is in the account", ex.getMessage());
    }
}
