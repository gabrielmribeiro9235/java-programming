package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class TenValues {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d ", n + i);
        }
    }
}
