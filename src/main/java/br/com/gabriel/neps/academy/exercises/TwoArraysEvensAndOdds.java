package br.com.gabriel.neps.academy.exercises;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TwoArraysEvensAndOdds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            int n = scanner.nextInt();

            if (n % 2 == 0) {
                evens.add(n);
            } else {
                odds.add(n);
            }
        }

        evens.forEach(n -> System.out.print(n + " "));
        System.out.println();
        odds.forEach(n -> System.out.print(n + " "));
    }
}
