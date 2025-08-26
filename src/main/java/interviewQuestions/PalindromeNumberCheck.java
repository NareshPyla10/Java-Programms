package interviewQuestions;

public class PalindromeNumberCheck {
    public static void main(String[] args) {
        int number = 121;
        int original = number;
        int reverseNumber = 0;

        while (number!=0){
            int digit = number%10;
            reverseNumber = reverseNumber*10+digit;
            number = number/10;
        }

        if(original==reverseNumber){
            System.out.println("Palindrome Number");
        }else{
            System.out.println("Not a Palindrome Number");
        }
    }
}
