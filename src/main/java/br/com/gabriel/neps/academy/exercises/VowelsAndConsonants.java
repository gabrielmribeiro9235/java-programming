package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class VowelsAndConsonants {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        StringBuilder vowels = new StringBuilder();
        StringBuilder consonants = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowels.append(c);
            } else {
                consonants.append(c);
            }
        }

        System.out.println("Vogais: " + vowels);
        System.out.println("Consoantes: " + consonants);
    }
}
