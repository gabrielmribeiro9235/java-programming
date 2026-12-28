package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class DominoesOBI2019 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        System.out.println(((N + 1) * (N + 2)) / 2);
    }
}
