package com.example.demo;

import java.util.Scanner;

public class StringReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // 1️⃣ Using StringBuilder.reverse()
        String reversed1 = new StringBuilder(input).reverse().toString();
        System.out.println("Reversed using StringBuilder: " + reversed1);

        // 2️⃣ Using a custom loop
        String reversed2 = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed2 += input.charAt(i);
        }
        System.out.println("Reversed using loop: " + reversed2);

        sc.close();
    }
}
