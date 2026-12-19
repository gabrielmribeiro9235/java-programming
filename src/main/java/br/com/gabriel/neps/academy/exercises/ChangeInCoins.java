package br.com.gabriel.neps.academy.exercises;

import java.util.Arrays;
import java.util.Scanner;

public class ChangeInCoins {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int C = scanner.nextInt();

        int[] coins = {100, 50, 25, 10, 5, 1};
        int[] numberOfCoins = new int[coins.length];

        for (int i = 0; i < coins.length; i++) {
            numberOfCoins[i] = C / coins[i];
            C = C % coins[i];
        }

        int total = Arrays.stream(numberOfCoins).sum();

        System.out.println(total);
        for (int n : numberOfCoins) {
            System.out.println(n);
        }
    }
}
