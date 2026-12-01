package com.dsa.patterns;

import java.util.Scanner;

public class Pattern12 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("Enter the number of lines: ");
        var n = sc.nextInt();
        int i,j,start=1;
        for (i=1; i<=n; i++){
            if (i%2 == 0) {
                start = 0;
            } else {
                start = 1;
            }
            for (j=1; j<=i; j++){
                System.out.print(start + " ");
                start = 1-start;
            }
            System.out.println();
        }
    }
}
