package com.esprit.codingchallenge;

public class CountVowel {
    static void main(String[] args) {
        String input = "mawuli";
        String vowel = "aeiuoAEIUO";

        long count = input.chars()
                .mapToObj(value -> (char) value)
                .filter(character -> vowel.indexOf(character) >= 0)
                .count();
        System.out.println(count);
    }
}
