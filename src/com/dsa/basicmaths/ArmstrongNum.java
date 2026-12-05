package com.dsa.basicmaths;

import java.util.Scanner;

public class ArmstrongNum {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        var n = sc.nextInt();
        if (n < 0) {
            System.out.println("Negative numbers are not Armstrong numbers.");
            return;
        }
        if (n>0 && n<10){
            System.out.println("Single digit numbers are always Armstrong numbers.");
            return;
        }
        int temp = n,ld;
        var count =0;
        while (temp != 0){
            ld = temp%10;
            temp /= 10;
            count++;
        }
        temp=n;
        var armNum = 0L;
        while (temp!=0){
            ld = temp % 10;
            armNum = armNum + (int)Math.pow(ld,count);
            temp /= 10;
        }
        if (armNum == n){
            System.out.println(n + " is a Armstrong number.");
        } else {
            System.out.println(n + " is not an Armstrong number.");
        }
        sc.close();
    }
}
