package programms;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your Number: ");

        int number = scanner.nextInt();
        String str = String.valueOf(number);
        int sum =0 ;

        for (int i=0;i<str.length();i++){
            int a = Integer.valueOf(str.charAt(i)-'0');
            double aCube = Math.pow(a,str.length());
            sum += aCube;
        }

        if(number==sum){
            System.out.println("Armstrong Number");
        }else{
            System.out.println("Not a Armstrong Number");
        }
    }
}
