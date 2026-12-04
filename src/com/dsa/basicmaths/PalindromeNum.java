package com.dsa.basicmaths;

import java.util.Scanner;

public class PalindromeNum {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        var number = sc.nextInt();
        if (number < 0) {
            System.out.println("Not a Palindrome");
            return;
        }
        var temp = number;
        var remainder = 0;
        while (temp!=0){
            var lastDigit = temp%10;
            remainder = remainder *10 + lastDigit;
            temp /= 10;
        }
        if (remainder == number) {
            System.out.println("The number "+ number +" is a Palindrome number");
        } else {
            System.out.println("The number "+ number +" is not a Palindrome number");
        }
        sc.close();
    }
}
