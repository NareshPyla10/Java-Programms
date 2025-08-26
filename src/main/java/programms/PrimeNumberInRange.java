package programms;

import java.util.Scanner;

public class PrimeNumberInRange {
    public static void main(String[] args) {
        int first = 2;
        int last = 30;

        for (int i=first;i<=last;i++){
            int count = 0;
            for (int j=1;j<=i;j++){
                if(i%j==0){
                    count++;
                }
            }

            if(count==2){
                System.out.print(i+ " ");
            }
        }
    }
}
