package com.esprit.capitalone;

public class Solution {
    public  String compute(int[] numbers) {
        boolean isIncreasing = true;
        boolean isDecreasing = true;
        for (int i = 2; i < numbers.length; i=i+2) {
            if(numbers[i] <= numbers[i-2]) {
                isIncreasing = false;
            }
            if(numbers[i] >=  numbers[i-2]){
                isDecreasing = false;
            }
        }
        if(isIncreasing) {
            return "Increasing";
        }
        if (isDecreasing) {
            return "Decreasing";
        }
        return "none";
    }

    public  static void main(String[] args) {
        int[] increasingNumbers = new int[] {12, 65, 15, 72, 19, 72};
        int[] decreasingNumbers = new int[] {666, 17, 66, 5, 6, 23};
        int[] noneNumbers = new int[] {12, 1, 54, 5, 19, 14};

        Solution solution = new Solution();
        String computedIncreasingNumbers = solution.compute(increasingNumbers);
        String computedDecreasingNumbers = solution.compute(decreasingNumbers);
        String computedNoneNumbers = solution.compute(noneNumbers);

        System.out.println(computedIncreasingNumbers);
        System.out.println(computedDecreasingNumbers);
        System.out.println(computedNoneNumbers);
    }
}
