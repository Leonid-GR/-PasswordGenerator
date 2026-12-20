package org.example;

import org.junit.jupiter.api.Test;
import
import static org.junit.jupiter.api.Assertions.*;

public class PasswordGeneratorTest {

    @Test
    public void testPasswordLength() {

        PasswordGenerator generator = new PasswordGenerator();

        String password = generator.generatePassword(10);

        assertEquals(10, password.length());
    }

    @Test
    public void testDifferentPasswords() {

        PasswordGenerator generator = new PasswordGenerator();

        String password1 = generator.generatePassword(20);
        String password2 = generator.generatePassword(20);

        assertNotEquals(password1, password2);
    }
    @Test
    public void testPasswordIsNotEmpty() {
        PasswordGenerator generator = new PasswordGenerator();

        String password = generator.generatePassword(8);

        assertFalse(password.isEmpty());
    }
    @Test
    public void testPasswordContainsAllowedSymbols() {
        PasswordGenerator generator = new PasswordGenerator();
        String password = generator.generatePassword(15);
        String symbols = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%";

        for (int i = 0; i < password.length(); i++) {
            assertTrue(symbols.contains(String.valueOf(password.charAt(i))));
        }
    }
}
