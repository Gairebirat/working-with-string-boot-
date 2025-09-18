package com.example.demo;

import java.util.Scanner;

public class WordCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // Remove leading/trailing spaces and split by one or more spaces
        String[] words = sentence.trim().split("\\s+");

        // Count words
        int wordCount = (sentence.trim().isEmpty()) ? 0 : words.length;

        System.out.println("Number of words: " + wordCount);

        sc.close();
    }
}
