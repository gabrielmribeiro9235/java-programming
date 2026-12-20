package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class Title {
    private static String title(String f) {
        String[] words = f.split(" ");

        StringBuilder builder = new StringBuilder();
        for (String word : words) {
            builder.append(String.valueOf(word.charAt(0)).toUpperCase()).
                    append(word.substring(1).toLowerCase()).
                    append(" ");
        }

        return builder.substring(0, builder.length() - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(title(scanner.nextLine()));
    }
}
