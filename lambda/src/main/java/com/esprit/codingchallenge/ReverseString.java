package com.esprit.codingchallenge;


import java.util.stream.Stream;

public class ReverseString {
    static void main(String[] args) {
        //String reversed = reverseUsingStringBuilder("mawuli");
        String reversed = reverse("mawuli");
        System.out.println(reversed);
    }
    
    static String reverseUsingStringBuilder(String s) {
        return new StringBuilder(s).reverse().toString();
    }
    static String reverse(String s) {
        char[] array = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i = array.length -1; i >= 0 ; i--) {
            sb.append(array[i]);
        }
        return sb.toString();
    }
}
