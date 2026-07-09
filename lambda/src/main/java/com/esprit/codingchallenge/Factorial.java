package com.esprit.codingchallenge;

public class Factorial {
    static void main(String[] args) {
        int fact = fact(4);
        System.out.println(fact);
    }
    public static int fact(int n) {
        if (n <= 1) return 1;
        return n * fact(n - 1);
    }
}
