package interviewQuestions;

public class LargestNumber {
    public static void main(String[] args) {
        int a = 25;
        int b= 42;
        int c = 17;

        if(a>b && a>c){
            System.out.println(a + " is greater number than other two");
        } else if (b>a && b>c) {
            System.out.println(b + " is greater number than other two");
        }else{
            System.out.println(c + " is greater number than other two");
        }
    }
}
