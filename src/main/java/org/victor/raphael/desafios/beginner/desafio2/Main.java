package org.victor.raphael.desafios.beginner.desafio2;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;


/**
 * IMPORTANT:
 * O nome da classe deve ser "Main" para que a sua solução execute
 * Class name must be "Main" for your solution to execute
 * El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {


    public static void main(String[] args) throws IOException {
        Locale.setDefault(Locale.US);

        Scanner scanner = new Scanner(System.in);

        double pi = 3.14159;
        double R = scanner.nextDouble();

        double A = pi * Math.pow(R, 2);

        System.out.printf("A=%.4f%n", A);
    }
}
