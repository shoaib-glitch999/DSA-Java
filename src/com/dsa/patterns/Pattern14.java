package com.dsa.patterns;

import java.util.Scanner;

public class Pattern14 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("Enter the number of lines: ");
        var n = sc.nextInt();
        int i,j,counter=1;
        for (i=1; i<=n; i++){
            for (j=1; j<=i; j++){
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }
}
