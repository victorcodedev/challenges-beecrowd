package org.victor.raphael.desafios.beginner.desafio8;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        int EmployeeNumber, workedHours;
        double amountPerHour, salary;


        EmployeeNumber = scanner.nextInt();
        workedHours = scanner.nextInt();
        amountPerHour = scanner.nextDouble();

        salary = workedHours * amountPerHour;

        System.out.println("NUMBER = " + EmployeeNumber);
        System.out.printf("SALARY = U$ %.2f%n", salary);


    }
}
