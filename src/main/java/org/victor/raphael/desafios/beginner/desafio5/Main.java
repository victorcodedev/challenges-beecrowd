package org.victor.raphael.desafios.beginner.desafio5;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        double A, B;

        A = scanner.nextDouble();
        B = scanner.nextDouble();

        double MEDIA = ((A * 3.5) + (B * 7.5)) / (3.5 + 7.5);

        System.out.printf("MEDIA = %.5f%n", MEDIA);

    }
}
