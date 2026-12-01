package com.dsa.patterns;

import java.util.Scanner;

public class Pattern17 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number of character lines: ");
        var n = sc.nextInt();
        int i,j;
        char ch = 'A';
        for (i=1; i<=n; i++){
            for (j=1; j<=i; j++){
                System.out.print(ch);
            }
            ch++;
            System.out.println();
        }
    }
}
