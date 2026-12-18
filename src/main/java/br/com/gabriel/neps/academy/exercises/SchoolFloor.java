package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class SchoolFloor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int L = scanner.nextInt();
        int C = scanner.nextInt();

        int type1 = L * C + (L - 1) * (C - 1);
        int type2 = (L - 1) * 2 + (C - 1) * 2;

        System.out.println(type1);
        System.out.println(type2);
    }
}
