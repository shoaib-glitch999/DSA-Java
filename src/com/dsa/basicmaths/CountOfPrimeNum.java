package com.dsa.basicmaths;

import java.util.Scanner;

public class CountOfPrimeNum {
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)){
            System.out.print("Enter the number: ");
            var n = sc.nextInt();
            if (n <= 1){
                System.out.print("Prime Numbers are greater than 1");
                return;
            }
            int i,j,count=0;
            for (i=2; i<=n; i++){
                boolean isPrime = true;
                for (j=2; j*j <= i; j++){
                    if (i%j == 0){
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime){
                    System.out.print(i+" ");
                    count++;
                }
            }

            System.out.println("\nThe count the prime numbers till " + n + ": " + count);
        }
    }
}
