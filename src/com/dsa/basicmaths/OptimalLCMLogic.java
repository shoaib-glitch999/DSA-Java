package com.dsa.basicmaths;

import java.util.Scanner;

public class OptimalLCMLogic {
    public static int calcGCD(int num1, int num2){
        while (num2 != 0){
            var remainder = num1 % num2;
            num1 =  num2;
            num2 = remainder;
        }
        return num1;
    }
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)){
            System.out.print("Enter the num1: ");
            var num1 = sc.nextInt();
            System.out.print("Enter the num2: ");
            var num2 = sc.nextInt();

            var product = num1 * num2;

            var lcm = product / calcGCD(num1, num2);

            System.out.println("The LCM of two numbers: "+lcm);
        }
    }
}
