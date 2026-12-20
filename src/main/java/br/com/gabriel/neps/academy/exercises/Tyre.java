package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class Tyre {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt();

        System.out.println(n - m);
    }
}
