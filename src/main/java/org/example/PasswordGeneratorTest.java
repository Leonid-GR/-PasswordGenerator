package org.example;

import org.junit.Test;


import static org.junit.jupiter.api.Assertions.*;

public class PasswordGeneratorTest {

    @Test
    public void testPasswordLength() {

        PasswordGenerator generator = new PasswordGenerator();

        String password = generator.generatePassword(10);

        assertEquals(10, password.length());
    }
}
