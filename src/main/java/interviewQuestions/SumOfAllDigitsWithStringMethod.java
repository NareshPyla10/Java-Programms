package interviewQuestions;

public class SumOfAllDigitsWithStringMethod {
    public static void main(String[] args) {
        int number = 1234;
        int sum = 0;
        String word = String.valueOf(number);

        for (int i=0;i<word.length();i++){
            int digit = Character.getNumericValue(word.charAt(i));
            sum += digit;
        }
        System.out.println(sum);

    }
}
