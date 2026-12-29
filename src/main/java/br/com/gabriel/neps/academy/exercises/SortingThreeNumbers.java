package br.com.gabriel.neps.academy.exercises;

import java.util.Scanner;

public class SortingThreeNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] nums = new int[3];

        for (int i = 0; i < 3; i++) {
            int n = scanner.nextInt();

            if (i == 0) {
                nums[0] = n;
                continue;
            }

            int index = 0;

            for (int j = 0; j < i; j++) {
                if (n <= nums[j]) {
                    break;
                }
                index++;
            }

            for (int j = i; j > index; j--) {
                nums[j] = nums[j - 1];
            }

            nums[index] = n;
        }

        for (int n : nums) {
            System.out.println(n);
        }
    }
}
