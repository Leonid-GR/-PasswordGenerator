import org.example.PasswordGenerator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordGeneratorTest {
    PasswordGenerator generator = new PasswordGenerator();


    @Test
    public void testPasswordLength() {

        String password = generator.generatePassword(10);

        assertEquals(10, password.length());
    }

    @Test
    public void testDifferentPasswords() {

        String password1 = generator.generatePassword(20);
        String password2 = generator.generatePassword(20);

        assertNotEquals(password1, password2);
    }
    @Test
    public void testPasswordIsNotEmpty() {

        String password = generator.generatePassword(8);

        assertFalse(password.isEmpty());
    }
    @Test
    public void testPasswordContainsAllowedSymbols() {
        String password = generator.generatePassword(15);
        String symbols = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%";

        for (int i = 0; i < password.length(); i++) {
            assertTrue(symbols.contains(String.valueOf(password.charAt(i))));
        }
    }
    @Test
    public void testShortPassword() {
        String password = generator.generatePassword(1);
        assertEquals(1, password.length());
    }
    @Test
    public void testLongPassword() {
        String password = generator.generatePassword(100);
        assertEquals(100, password.length());
    }
    @Test
    public void testZeroLengthPassword() {
        String password = generator.generatePassword(0);
        assertEquals(0, password.length());
    }
    @Test
    public void testSecondPasswordGeneration() {
        String password = generator.generatePassword(20);
        assertEquals(20, password.length());
    }
    @Test
    public void testPasswordIsString() {
        String password = generator.generatePassword(12);
        assertNotNull(password);
    }
}
