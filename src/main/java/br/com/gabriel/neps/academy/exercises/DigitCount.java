package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class DigitCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[10];

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            String current = String.valueOf(scanner.nextInt());

            for (Character c : current.toCharArray()) {
                numbers[Integer.parseInt(c.toString())]++;
            }
        }

        for (int i = 0; i < numbers.length; i++) {
            System.out.printf("%d - %d\n", i, numbers[i]);
        }
    }
}
