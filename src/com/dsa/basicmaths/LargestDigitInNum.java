package com.dsa.basicmaths;

import java.util.Scanner;

public class LargestDigitInNum {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        var n = sc.nextInt();
        int temp = Math.abs(n),largestDigit = 0;
        while (temp!=0){
            int lastDigit = temp % 10;
            if (lastDigit > largestDigit) {
                largestDigit = lastDigit;
            }
            temp /= 10;
        }
        System.out.println("The largest digit of " + n + " is: " + largestDigit);
        sc.close();
    }
}
