package com.example.demo;

import java.util.Scanner;

public class StringCompressor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string to compress: ");
        String input = sc.nextLine();

        if (input.isEmpty()) {
            System.out.println("Empty string!");
            sc.close();
            return;
        }

        StringBuilder compressed = new StringBuilder();

        int count = 1;
        for (int i = 0; i < input.length(); i++) {
            // Check if next character is the same
            if (i + 1 < input.length() && input.charAt(i) == input.charAt(i + 1)) {
                count++;
            } else {
                // Append current character and its count if count > 1
                compressed.append(input.charAt(i));
                if (count > 1) {
                    compressed.append(count);
                }
                count = 1; // reset count
            }
        }

        System.out.println("Compressed string: " + compressed.toString());
        sc.close();
    }
}
