package org.victor.raphael.desafios.beginner.desafio10;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        int code1, quantity1;
        int code2, quantity2;
        double price1, price2;

        code1 = scanner.nextInt();
        quantity1 = scanner.nextInt();
        price1 = scanner.nextDouble();

        code2 = scanner.nextInt();
        quantity2 = scanner.nextInt();
        price2 = scanner.nextDouble();

        double total = (quantity1 * price1) + (quantity2 * price2);

        System.out.printf("VALOR A PAGAR: R$ %.2f%n", total);

    }
}
