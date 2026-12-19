package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class HelicopterEscape {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int h = scanner.nextInt();
        int p = scanner.nextInt();
        int f = scanner.nextInt();
        int d = scanner.nextInt();

        h = (h + 16 - f) % 16;
        p = (p + 16 - f) % 16;

        if (d == 1) {
            if (h < p) {
                System.out.println("S");
                return;
            }

            System.out.println("N");
            return;
        }

        if (h > p) {
            System.out.println("S");
            return;
        }

        System.out.println("N");
    }
}
