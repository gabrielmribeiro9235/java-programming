package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class SwappedBoots {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        int[] boots = new int[31];
        int pairs = 0;

        for (int i = 0; i < n; i++) {
            String[] line = scanner.nextLine().split(" ");
            int number = Integer.parseInt(line[0]);
            String type = line[1];

            if (type.equals("D")) {
                boots[number - 30]++;
                if (boots[number - 30] <= 0) {
                    pairs++;
                }
            } else {
                boots[number - 30]--;
                if (boots[number - 30] >= 0) {
                    pairs++;
                }
            }
        }

        System.out.println(pairs);
    }
}
