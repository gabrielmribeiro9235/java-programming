package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class QueueOBI2014 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n1 = scanner.nextInt();
        int[] queue = new int[n1];

        for (int i = 0; i < n1; i++) {
            queue[i] = scanner.nextInt();
        }

        int n2 = scanner.nextInt();

        for (int i = 0; i < n2; i++) {
            int dequeued = scanner.nextInt();

            int index = -1;
            for (int j = 0; j < queue.length; j++) {
                if (queue[j] == dequeued) {
                    index = j;
                    break;
                }
            }

            if (index == -1) break;

            for (int j = index; j < queue.length - 1; j++) {
                queue[j] = queue[j + 1];
            }
        }

        for (int i = 0; i < n1 - n2; i++) {
            System.out.print(queue[i] + " ");
        }
    }
}
