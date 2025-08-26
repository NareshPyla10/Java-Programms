package programms;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your string: ");
        String original = scanner.nextLine();
        String reverseString = "";

        for(int i= original.length()-1;i>=0;i--){
            reverseString += original.charAt(i)+"";
        }
        if(original.equals(reverseString)){
            System.out.println("It is palindrome");
        }else {
            System.out.println("It is Not a palindrome");
        }
    }
}
