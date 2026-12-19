package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class MobileOBI2015 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int A = scanner.nextInt();
        int B = scanner.nextInt();
        int C = scanner.nextInt();
        int D = scanner.nextInt();

        if (B != C || D != 2 * B || A != 2 * D) {
            System.out.println("N");
            return;
        }

        System.out.println("S");
    }
}
