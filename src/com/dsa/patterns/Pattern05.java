package com.dsa.patterns;

import java.util.Scanner;

public class Pattern05 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        var n = sc.nextInt();
        for (var i=n; i>=1; i--){
            for (var j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
