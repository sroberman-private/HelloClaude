package com.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7};
        int target = 8;

        List<int[]> pairs = Utils.twoSumNumbers(numbers, target);

        System.out.println("Pairs that sum to " + target + ":");
        for (int[] pair : pairs) {
            System.out.println(pair[0] + " + " + pair[1]);
        }
    }
}
