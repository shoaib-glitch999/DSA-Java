package com.dsa.basicmaths;

import java.util.Scanner;

public class OptimalGCDOFTwoNums {
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)){
            System.out.print("Enter the num1: ");
            var num1 = sc.nextInt();
            System.out.print("Enter the num2: ");
            var num2 = sc.nextInt();

            int temp1 = num1, temp2 = num2;
            while (temp2 != 0){
                var remainder = temp1%temp2;
                temp1 = temp2;
                temp2 = remainder;
            }
            var gcd = temp1;
            System.out.println("The GCD of "+num1+","+num2+" : "+gcd);
        }
    }
}
