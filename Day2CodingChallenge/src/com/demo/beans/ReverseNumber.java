package com.demo.beans;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        int reversed = 0;
        while (n != 0) {
            int digit = n % 10;         // get last digit
            reversed = reversed * 10 + digit; // append digit
            n /= 10;                    // remove last digit
        }

        System.out.println("Reversed number: " + reversed);
    }
}
