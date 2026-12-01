package com.dsa.patterns;

import java.util.Scanner;

public class Pattern18 {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number of character lines: ");
        var n = sc.nextInt();
        int row,space,charac;
        for (row=1; row<=n; row++){
            char ch = 'A';
            //spaces
            for (space=1; space<=n-row; space++){
                System.out.print("  ");
            }
            //characters
            for (charac=1; charac<=row; charac++){
                System.out.print(ch+" ");
                ch++;
            }
            ch-=2;
            for (charac=1; charac<=row-1; charac++){
                System.out.print(ch+" ");
                ch--;
            }
            System.out.println();
        }

    }
}
