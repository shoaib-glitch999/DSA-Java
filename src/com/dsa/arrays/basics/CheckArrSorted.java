package com.dsa.arrays.basics;

import java.util.Arrays;
import java.util.Scanner;

public class CheckArrSorted {
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)){
            System.out.print("Enter the size of the Array: ");
            var size = sc.nextInt();
            var arr = new int[size];
            System.out.print("Enter the Array Elements: ");
            var isSorted = true;
            arr[0] = sc.nextInt();
            for (var i=1; i<size; i++){
                arr[i] = sc.nextInt();
                if (arr[i] < arr[i-1]){
                    isSorted = false;
                    break;
                }
            }
            if (isSorted){
                System.out.println("The Array "+ Arrays.toString(arr)+" is sorted");
            } else {
                System.out.println("The Array "+ Arrays.toString(arr)+" is not sorted");
            }
        }
    }
}
