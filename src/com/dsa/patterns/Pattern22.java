package com.dsa.patterns;

import java.util.Scanner;

public class Pattern22 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number of lines: ");
        var n = sc.nextInt();
        int i,j;
        //Approach 1
        /*for (i=1; i<=n; i++){
            if (i==1 || i==n) {
                for (j=1; j<=n; j++){
                    System.out.print("* ");
                }
            } else {
                for (j=1; j<=n; j++){
                    if ((i!=1 && i!=n) && (j==1 || j==n)){
                        System.out.print("* ");
                    } else  {
                        System.out.print("  ");
                    }
                }
            }
            System.out.println();
        }*/
        //Approach 2
        for (i=1; i<=n; i++) {
            for (j=1; j<=n; j++) {

                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
        sc.close();
    }
}
