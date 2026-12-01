package com.dsa.patterns;

import java.util.Scanner;

public class Pattern13 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("Enter the number of lines: ");
        var n = sc.nextInt();
        int i,j,space,k;
        for (i=1; i<=n; i++){
            for (j=1; j<=i; j++){
                System.out.print(j+" ");
            }
            for (space=i; space<=2*n-i; space++){
                System.out.print("  ");
            }
            for (k=i; k>=1; k--){
                System.out.print(k+" ");
            }
            System.out.println();
        }
    }
}
