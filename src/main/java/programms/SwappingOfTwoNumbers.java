package programms;

public class SwappingOfTwoNumbers {
    public static void main(String[] args) {
        int firstNumber = 10;
        int secondNumber = 27;
        System.out.println("Before swapping Numbers: ");
        System.out.println(firstNumber);
        System.out.println(secondNumber);

        int thirdNumber = firstNumber;
        firstNumber = secondNumber;
        secondNumber = thirdNumber;

        System.out.println("After swapping Numbers: ");
        System.out.println(firstNumber);
        System.out.println(secondNumber);
    }
}
