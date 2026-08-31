package main.java.com.zut;

import org.junit.jupiter.api.Test;

import com.zut.BankAccount;

import static org.junit.jupiter.api.Assertions.assertEquals;
    
public class BankAccountTest {
    
      @Test
    void testDeposit() {
        // Arrange
        BankAccount account = new BankAccount();
        // Act
        account.deposit(100);
        // Assert
        assertEquals(100, account.balance);
    
    }   

}
