package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class MagicSquare3x3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] lineSums = new int[3];
        int[] columnSums = new int[3];
        int mainDiagonal = 0;
        int secondaryDiagonal = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int n = scanner.nextInt();
                lineSums[i] += n;
                columnSums[j] += n;
                if (i == j) {
                    mainDiagonal += n;
                }
                if (i + j == 2) {
                    secondaryDiagonal += n;
                }
            }
        }

        int target = mainDiagonal;
        for (int i = 0; i < 3; i++) {
            if (secondaryDiagonal != target || lineSums[i] != target || columnSums[i] != target) {
                System.out.println("NAO");
                return;
            }
        }

        System.out.println("SIM");
    }
}
