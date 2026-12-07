
package com.dsa.basicmaths;

import java.util.Scanner;

public class CheckPrime {
    public static void main(String[] args) {

        try (var sc = new Scanner(System.in)) {

            System.out.print("Enter the number: ");
            var num = sc.nextInt();

            if (num <= 1) {
                System.out.println(num + " is not a prime number.");
                return;
            }

            boolean isPrime = true;

            for (var i=2; i*i <= num; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(num + " is a prime number.");
            } else {
                System.out.println(num + " is not a prime number.");
            }
        }
    }
}
