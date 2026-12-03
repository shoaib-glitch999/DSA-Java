package com.dsa.patterns;

import java.util.Scanner;

public class Pattern23 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        var n = sc.nextInt();
        int i,j,size=2*n-1;
        for (i=1; i<=size; i++){
            for (j=1; j<=size; j++){

                int top=i-1, bottom=2*n-1-i, left=j-1, right=2*n-1-j;
                //cal minimum value of all four directions.
                int minValue = Math.min(
                        Math.min(top,bottom),
                        Math.min(left,right)
                );
                //subtract from n to get the actual value
                int value = n - minValue;
                //print the value
                System.out.print(value+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
