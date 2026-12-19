package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class RowSumsOfA3x3Matrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] linesSum = new int[3];

        for (int i = 0; i < linesSum.length; i++) {
            for (int j = 0; j < linesSum.length; j++) {
                linesSum[i] += scanner.nextInt();
            }
        }

        for (int i = 0; i < linesSum.length; i++) {
            System.out.printf("Linha %d: %d\n", i, linesSum[i]);
        }
    }
}
