package interviewQuestions;

public class FibonacciSeries {
    public static void main(String[] args) {
        int firstNumber = 0;
        int secondNumber = 1;

        for (int i=1;i<=10;i++){
            System.out.print(firstNumber+ " ");
            int thirdNumber = firstNumber+secondNumber;
            firstNumber = secondNumber;
            secondNumber = thirdNumber;
        }
    }
}
