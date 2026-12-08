package com.dsa.basicmaths;

import java.util.Scanner;

public class DivisorsOfNum {
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)){
            System.out.print("Enter the number: ");
            var num = sc.nextInt();
            System.out.print("The divisors of the number "+num+" are: ");
            for (var i=1; i<=num; i++){
                if (num%i == 0){
                    System.out.print(i+" ");
                }
            }
        }
    }
}
