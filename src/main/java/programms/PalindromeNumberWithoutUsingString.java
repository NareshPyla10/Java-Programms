package programms;

public class PalindromeNumberWithoutUsingString {
    public static void main(String[] args) {
        int number = 123;
        int originalNumber = number;
        int reverseNumber = 0;

        while (number>0){
            int digit = number%10;
            reverseNumber = reverseNumber*10+digit;
            number = number/10;
        }

        if(originalNumber==reverseNumber){
            System.out.println("Palindrome Number");
        }else{
            System.out.println("Not a Palindrome Number");
        }
    }
}
