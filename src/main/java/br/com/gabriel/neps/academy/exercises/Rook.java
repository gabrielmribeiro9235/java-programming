package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class Rook {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int order = scanner.nextInt();
        int[][] mat = new int[order][order];

        for (int i = 0; i < order; i++) {
            for (int j = 0; j < order; j++) {
                mat[i][j] = scanner.nextInt();
            }
        }

        int[] sumLines = new int[order];
        int[] sumColumns = new int[order];

        for (int i = 0; i < order; i++) {
            for (int j = 0; j < order; j++) {
                sumLines[i] += mat[i][j];
                sumColumns[i] += mat[j][i];
            }
        }

        int maxLine = 0;
        int maxColumn = 0;
        for (int i = 0; i < order; i++) {
            for (int j = 0; j < order; j++) {
                if (sumLines[i] + sumColumns[j] - 2 * mat[i][j] > sumLines[maxLine] + sumColumns[maxColumn] - 2 * mat[maxLine][maxColumn]) {
                    maxLine = i;
                    maxColumn = j;
                }
            }
        }

        System.out.println(sumLines[maxLine] + sumColumns[maxColumn] - 2 * mat[maxLine][maxColumn]);
    }
}
