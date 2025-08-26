package interviewQuestions;

public class LCM {
    public static void main(String[] args) {
        int a = 4;
        int b = 6;
        int gcd = 1;
        int multiply = a*b;

        while (b!=0){
            int temp = b;
            b = a%b;
            a = temp;
        }

        int result = multiply/a;
        System.out.println(result);
    }
}
