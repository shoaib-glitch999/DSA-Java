package com.dsa.patterns;

import java.util.Scanner;

public class Pattern09 {
    public static void main(String[] args) {
        System.out.println("Enter the number of lines: ");
        var sc = new Scanner(System.in);
        var n = sc.nextInt();
        int i,j,k;
        for (i=1; i<=n; i++) {
            for (j=1; j<n-i+1; j++) {
                System.out.print("  ");
            }
            for (k=1; k<=2*i-1; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (i=1; i<=n; i++) {
            for (j=1; j<i; j++) {
                System.out.print("  ");
            }
            for (k=1; k<=2*(n-i)+1; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
