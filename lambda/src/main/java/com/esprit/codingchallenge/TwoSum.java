package com.esprit.codingchallenge;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] input = new int[]{1,2, 7, 11, 4};
        int target = 9;
        int[] result = twoSum(input, target);
        System.out.println(result[0] + " " + result[1]);
    }

    //public static int[] twoSumMap(int[] input, int target) {
    //    Map<Integer, Integer> map = new HashMap<>();
    //    for (int i = 0; i < input.length; i++) {
    //        int complement = target - input[i];
    //        if(map.containsKey(complement)) {
    //            return new int[]{};
    //        }
    //        map.put(input[i], )
    //    }
    //}

    public static int[] twoSum(int[] input, int target) {
        for (int i = 0; i < input.length; i++) {
            for (int j = 1; j < input.length -1; j++) {
                if(input[i] + input[j] == target) {
                    return new int[]{input[i], input[j]};
                }
            }
        }
        return new int[]{};
    }

}
