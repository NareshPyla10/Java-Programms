package programms;

public interface FactorialNumber1 {
    public static void main(String[] args) {
        int number = 5;
        int sum = 0;
        int product = 1;

        for (int i=1;i<=number;i++){
            product = product*i;
            sum += sum;
        }

        System.out.println(product);
    }
}
