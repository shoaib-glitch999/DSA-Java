package com.dsa.basicmaths;

import java.util.Scanner;

public class FactorialOfNum {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        var n = sc.nextInt();
        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers");
            return;
        }
        if (n == 0){
            System.out.println("The "+n+"!"+" is always 1.");
            return;
        }
        var fact = 1L;
        for(var i=1; i<=n; i++){
            fact *= i;
        }
        System.out.println("The Factorial of "+n+"! is: "+fact);
        sc.close();
    }
}
