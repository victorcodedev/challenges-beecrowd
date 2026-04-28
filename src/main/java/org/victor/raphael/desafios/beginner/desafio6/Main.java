package org.victor.raphael.desafios.beginner.desafio6;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        double A, B, C, MEDIA;

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        A = scanner.nextDouble();
        B = scanner.nextDouble();
        C = scanner.nextDouble();

        MEDIA = ((A * 2) + (B * 3) + (C * 5)) / (2 + 3 + 5);

        System.out.printf("MEDIA = %.1f%n", MEDIA);
    }
}
