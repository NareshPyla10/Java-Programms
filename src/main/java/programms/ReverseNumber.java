package programms;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        int actualNumber;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your Number: ");
        actualNumber = scanner.nextInt();
        int answer =0;

        while (actualNumber>0){
            int expectedNumber = actualNumber%10;
            answer = answer*10+expectedNumber;
            actualNumber = actualNumber/10;
        }
        System.out.println(answer);
    }
}
