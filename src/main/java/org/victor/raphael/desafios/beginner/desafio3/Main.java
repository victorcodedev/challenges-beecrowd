package org.victor.raphael.desafios.beginner.desafio3;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        int A, B, SOMA;

        Scanner scanner = new Scanner(System.in);

        A = scanner.nextInt();
        B = scanner.nextInt();

        SOMA = A + B;

        System.out.println("SOMA = " + SOMA);

    }

}
