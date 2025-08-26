package programms;

import java.util.Map;
import java.util.Scanner;

public class PrimeNumber2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your number: ");
        int number = scanner.nextInt();
        boolean isPrime = true;

        if (number<=1){
            isPrime = false;
        }
        for (int i=2;i<= Math.sqrt(number);i++){
            if(number%i==0){
                isPrime = false;
                break;
            }
        }

        if (isPrime){
            System.out.println("prime Number");
        }else{
            System.out.println("Not a prime Number");
        }
    }
}
