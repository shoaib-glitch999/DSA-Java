package com.dsa.basicmaths;

import java.util.Scanner;

public class GCDOfTwoNums {
    public static void main(String[] args) {
        try(var sc = new Scanner(System.in)) {
            System.out.print("Enter the num1: ");
            var num1 = sc.nextInt();
            System.out.print("Enter the num2: ");
            var num2 = sc.nextInt();

            var smallestNum = Math.min(num1, num2);
            var gcd = 0;
            for (int i = 1; i<= smallestNum; i++){
                if (num1%i == 0 && num2%i == 0){
                    if (i > gcd){
                        gcd = i;
                    }
                }
            }
            System.out.println("The GCD of "+num1+","+num2+": "+gcd);
        }
    }
}
