package com.esprit.leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.IntStream;

public class FizzBuzz {
    public static void main(String[] args) {
        // System.out.println(fizzBuz2(1, 20));
        int[] result = twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println(Arrays.toString(result));
    }

    static void fizzBuz(int n) {

        for (int i = 0; i < n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FIZZBUZZ");
            }
            if (i % 3 == 0) {
                System.out.println("FIZZ");
            }
            if (i % 5 == 0) {
                System.out.println("BUZZ");
            }

        }
    }

    static List<String> fizzBuz2(int start, int end) {

        Function<Integer, String> fn = i -> (i % 3 == 0 && i % 5 == 0)
                ? "fizzbuzz"
                : (i % 3 == 0 ? "fizz" : i % 5 == 0 ? "buzz" : String.valueOf(i));

        return IntStream.rangeClosed(start, end)
                .boxed()
                .map(fn)
                .toList();

    }

    //Input: nums = [2,7,11,15], target = 9
    // Output: [0,1]
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if(map.containsKey(target-nums[i])){
                return new int[]{map.get(target-nums[i]),i};
            }
            map.put(nums[i], i);
        }

        return new int[]{};
    }
    /*
    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for(int j=1; j<nums.length; j++) {
                if(nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

     */
}