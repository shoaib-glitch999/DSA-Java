package com.dsa.basicmaths;

import java.util.Scanner;

public class LCMOfTwoNums {
    public static void main(String[] args) {
        try (var sc = new Scanner(System.in)){
            System.out.print("Enter the num1: ");
            var num1 = sc.nextInt();
            System.out.print("Enter the num2: ");
            var num2 = sc.nextInt();

            var greatestNum = Math.max(num1, num2);
            var lcm=0;
            while (true){
                if (greatestNum%num1 == 0 && greatestNum%num2 == 0){
                    lcm = greatestNum;
                    break;
                }
                greatestNum++;
            }

            System.out.println("The LCM of "+num1+","+num2+": "+lcm);
        }
    }
}
