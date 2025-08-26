package programms;

import java.util.Scanner;

public class LengthOfTheString {
    public static void main(String[] args) {
        System.out.println("Enter your string: ");
        Scanner scanner = new Scanner(System.in);
        String word = scanner.nextLine();
        System.out.println(word.length());
    }
}
