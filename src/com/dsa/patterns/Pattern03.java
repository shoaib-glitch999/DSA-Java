package com.dsa.patterns;

import java.util.Scanner;

public class Pattern03 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("Enter the n value: ");
        var n = sc.nextInt();
        for (var i=1; i<=n;i++){
            for (var j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
