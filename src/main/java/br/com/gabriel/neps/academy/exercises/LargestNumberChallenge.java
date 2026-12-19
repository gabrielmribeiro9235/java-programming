package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class LargestNumberChallenge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int max = Integer.MIN_VALUE;

        int current;
        do {
            current = scanner.nextInt();

            max = Math.max(max, current);
        } while (current != 0);

        System.out.println(max);
    }
}
