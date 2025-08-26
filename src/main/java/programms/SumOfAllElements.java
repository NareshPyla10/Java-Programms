package programms;

public class SumOfAllElements {
    public static void main(String[] args) {
        int num = 12345;
        int sum =0;

        String number = String.valueOf(num);

        for (int i=1;i<=number.length();i++){
            int n = i;
            sum = sum + n;
        }
        System.out.println(sum);
    }
}
