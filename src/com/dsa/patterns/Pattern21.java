package com.dsa.patterns;

import java.util.Scanner;

public class Pattern21 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number of lines: ");
        var n = sc.nextInt();
        int i,space,j;

        //Upper Half
        for (i=1; i<=n; i++){
            //left stars
            for (j=1; j<=i; j++){
                System.out.print("* ");
            }
            //spaces
            for (space=1; space<=2*(n-i); space++){
                System.out.print("  ");
            }
            //right stars
            for (j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        //Lower Half
        for (i=2; i<=n; i++){
            //right stars
            for (j=1; j<=n-i+1; j++){
                System.out.print("* ");
            }
            //spaces
            for (space=1; space<=2*(i-1); space++){
                System.out.print("  ");
            }
            //right stars
            for (j=1; j<=n-i+1; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
