package com.example.demo;

import java.util.Scanner;

public class ReplaceSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // Convert sentence to StringBuilder
        StringBuilder sb = new StringBuilder(sentence);

        // Loop through each character
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == ' ') {
                sb.setCharAt(i, '-'); // Replace space with '-'
            }
        }

        System.out.println("Modified sentence: " + sb.toString());

        sc.close();
    }
}
