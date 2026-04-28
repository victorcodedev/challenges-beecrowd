package org.victor.raphael.desafios.beginner.desafio1;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        int A, B, X;

        Scanner scanner = new Scanner(System.in);

        A = scanner.nextInt();
        B = scanner.nextInt();

        X = A + B;

        System.out.println("X = " + X);

    }

}
