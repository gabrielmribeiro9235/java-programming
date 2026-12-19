package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class ParticleAccelerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int d = scanner.nextInt();

        System.out.println((d - 5) % 8);
    }
}
