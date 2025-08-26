package programms;

import java.util.Scanner;

public class CountVowelsAndConstant {
    public static void main(String[] args) {
        int count =0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your word: ");
        String word = scanner.nextLine();
        word.toLowerCase();

        for (int i=0;i<word.length();i++){
            char ch = word.charAt(i);
            if(ch == 'a' || ch== 'e' || ch =='i' || ch == 'o' || ch =='u'){
                count++;
                System.out.println(ch);
            }
        }
    }
}
