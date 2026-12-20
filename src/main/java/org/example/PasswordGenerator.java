
package org.example;

import java.util.Random;

public class PasswordGenerator {

    public String generatePassword(int length) {

        String symbols = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%";
        String password = "";

        Random random = new Random();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(symbols.length());
            password += symbols.charAt(index);
        }

        return password;
    }
}
