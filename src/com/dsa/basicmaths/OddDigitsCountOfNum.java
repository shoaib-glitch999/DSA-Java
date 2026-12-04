package com.dsa.basicmaths;

import java.util.Scanner;

public class OddDigitsCountOfNum {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        var n = sc.nextInt();
        int count=0;
        int temp = n;
        while (temp!=0){
            int lastDigit = temp%10;
            if (lastDigit%2 != 0) {
                count++;
            }
            temp/=10;
        }
        System.out.println("The count of all digits of " + n + " : " + count);
    }
}
