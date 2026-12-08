package com.dsa.arrays.basics;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)){
            System.out.print("Enter the size of the Array: ");
            var size = sc.nextInt();
            var arr = new int[size];
            System.out.print("Enter the Array Elements: ");
            for (var i=0; i<size; i++){
                arr[i] = sc.nextInt();
            }
            //reversing an original array
            int left=0, right=arr.length-1;
            while (left<=right){
                var temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
            //traverse the array
            System.out.print("The Reversed Array is: ");
            for (var i=0; i<size; i++){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
