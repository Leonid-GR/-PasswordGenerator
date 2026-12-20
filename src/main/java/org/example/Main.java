
package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        PasswordGenerator generator = new PasswordGenerator();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите длину пароля: ");
        int length = scanner.nextInt();

        String password = generator.generatePassword(length);

        System.out.println("Ваш пароль: " + password);
        System.out.println("Длина пароля: " + password.length());

    }
}

