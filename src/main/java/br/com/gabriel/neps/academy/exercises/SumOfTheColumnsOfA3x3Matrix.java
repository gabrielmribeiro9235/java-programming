package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class SumOfTheColumnsOfA3x3Matrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] columnsSum = new int[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                columnsSum[j] += scanner.nextInt();
            }
        }

        for (int i = 0; i < columnsSum.length; i++) {
            int sum = columnsSum[i];
            System.out.printf("Coluna %d: %d\n", i, sum);
        }
    }
}
