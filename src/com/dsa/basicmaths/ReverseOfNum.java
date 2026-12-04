package com.dsa.basicmaths;

import java.util.Scanner;

public class ReverseOfNum {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number to reverse: ");
        var n = sc.nextInt();
        var temp = n;
        int revNum = 0;
        while (temp!=0){
            var lastDigit = temp%10;
            revNum = revNum*10 + lastDigit;
            temp /= 10;
        }
        System.out.println("The Reverse of " + n + " is: " + revNum);
        sc.close();
    }
}
