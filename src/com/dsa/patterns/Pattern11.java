package com.dsa.patterns;

import java.util.Scanner;

public class Pattern11 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("Enter the number of lines: ");
        var n = sc.nextInt();
        int i,j;
        for (i=1; i<=n; i++){
            for(j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (i=2; i<=n; i++){
            for (j=n; j>=i; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
