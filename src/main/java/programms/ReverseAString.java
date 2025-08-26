package programms;

import java.util.Scanner;

public class ReverseAString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter you're Name: ");
        String name = scanner.nextLine();
        String reverseString = "";
//        for (int i=name.length(); i<=0;i--){
//            //System.out.println(name.charAt(i));
//            reverseString += name.charAt(i)+"";
//        }
//        System.out.println(reverseString);

        for (int i = name.length()-1;i>=0;i--){
            reverseString += name.charAt(i)+"";
        }
        System.out.println("The reverse of the string is: " + reverseString);
    }
}
