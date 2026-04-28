package org.victor.raphael.desafios.beginner.desafio9;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        String employeeName;
        Double salary, totalSales, total;

        employeeName = scanner.next();
        salary = scanner.nextDouble();
        totalSales = scanner.nextDouble();

        total = salary + (totalSales * 0.15);

        System.out.printf("TOTAL = R$ %.2f%n", total);

    }
}
