package org.victor.raphael.desafios.beginner.desafio4;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        int A, B, PROD;

        Scanner scanner = new Scanner(System.in);

        A = scanner.nextInt();
        B = scanner.nextInt();

        PROD = A * B;

        System.out.println("PROD = " + PROD);


    }


}
