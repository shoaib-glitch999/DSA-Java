package com.dsa.arrays.basics;

import java.util.Arrays;
import java.util.Scanner;

public class CountOfOddNumsInArr {
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)){
            System.out.print("Enter the size of the Array: ");
            var size = sc.nextInt();
            var arr = new int[size];
            System.out.print("Enter the Array Elements: ");
            var oddEleCount = 0;
            for (var i=0; i<size; i++){
                arr[i] = sc.nextInt();
                if (arr[i]%2 != 0) {
                    oddEleCount++;
                }
            }
            System.out.println("The Odd Elements Count of the Array "+ Arrays.toString(arr)+": "+ oddEleCount);
        }
    }
}
