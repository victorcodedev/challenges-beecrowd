package org.victor.raphael.desafios.beginner.desafio7;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        int A, B, C, D;
        int PRODUCT1, PRODUCT2, DIFERENCA;

        A = scanner.nextInt();
        B = scanner.nextInt();

        PRODUCT1 = A * B;

        C = scanner.nextInt();
        D = scanner.nextInt();

        PRODUCT2 = C * D;

        DIFERENCA = PRODUCT1 - PRODUCT2;

        System.out.println("DIFERENCA = " + DIFERENCA);


    }

}
