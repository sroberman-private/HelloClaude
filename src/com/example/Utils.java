package com.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Utils {

    public static List<int[]> twoSumNumbers(int[] numbers, int sum) {
        List<int[]> pairs = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();
        for (int n : numbers) {
            int complement = sum - n;
            if (seen.contains(complement)) {
                pairs.add(new int[]{complement, n});
            }
            seen.add(n);
        }
        return pairs;
    }
}
