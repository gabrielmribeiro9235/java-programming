package br.com.gabriel.neps.academy.exercises;

import java.util.*;

public class DigitCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (int i = 0; i < 10; i++) {
            map.put(String.valueOf(i).charAt(0), 0);
        }

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            List<Character> characterList =
                    String.valueOf(scanner.nextInt())
                            .chars()
                            .mapToObj(c -> (char) c)
                            .toList();

            for (Character c : characterList) {
                map.put(c, map.get(c) + 1);
            }
        }

        for (Map.Entry<Character, Integer> entries : map.entrySet()) {
            System.out.printf("%c - %d\n", entries.getKey(), entries.getValue());
        }
    }
}
