package com.dsa.patterns;

import java.util.Scanner;

public class Pattern19 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number of character lines: ");
        var n = sc.nextInt();
        int i, j;
        for (i=1; i<=n; i++){
            char ch = (char) ('A' + n - i);
            for (j=1; j<=i; j++){
                System.out.print(ch+" ");
                ch++;
            }
            System.out.println();
        }
    }
}
