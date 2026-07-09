package com.esprit.codingchallenge;

public class SecondHighestElement {
    static void main(String[]args) {
        int[] tab = new int[]{10, 30, 20, 50};
        System.out.println(findMax(tab));
    }

    static int findMax(int[]args) {
        int[] tab = new int[]{10, 30, 20, 50, 80, 90};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int value : tab) {
            if (value > first) {
                second = first;
                first = value;
            } else if(value > second && value != first) {
                second = value;
            }
        }
        return second;
    }
    public static int find(int[] arr) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }
        return second;
    }
}
