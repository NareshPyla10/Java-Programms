package interviewQuestions;

public class CountDigits {
    public static void main(String[] args) {
        int number = 1234;
        int count =0;

        if(number==0){
            count=1;
        }else {
            while (number !=0){
                count++;
                number = number/10;
            }
        }

        System.out.println(count);
    }
}
