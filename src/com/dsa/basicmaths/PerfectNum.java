package com.dsa.basicmaths;

import java.util.Scanner;

public class PerfectNum {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        var num = sc.nextInt();
        if (num <= 0) {
            System.out.println("Not a Perfect Number");
            sc.close();
            return;
        }
        var sum = 0L;
        for (var i = 1; i<= num /2; i++){
            if (num %i == 0){
                sum+=i;
            }
        }
        if (sum == num){
            System.out.println(num +" is a Perfect Number");
        } else {
            System.out.println(num +" is not a Perfect Number");
        }
        sc.close();
    }
}
