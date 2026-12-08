package com.dsa.arrays.basics;

import java.util.Arrays;
import java.util.Scanner;

public class SumOfArrElements {
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)){
            System.out.print("Enter the size of the Array: ");
            var size = sc.nextInt();
            var arr = new int[size];
            System.out.print("Enter the Array Elements: ");
            for (var i=0; i<size; i++){
                arr[i] = sc.nextInt();
            }
            var sum = 0;
            for (var i=0; i<size; i++){
                sum += arr[i];
            }
            System.out.println("The sum of the Array "+ Arrays.toString(arr)+": "+sum);
        }
    }
}
