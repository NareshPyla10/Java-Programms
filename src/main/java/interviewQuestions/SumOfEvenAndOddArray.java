package interviewQuestions;

public class SumOfEvenAndOddArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int eCount = 0;
        int oCount = 0;

        for (int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                eCount += arr[i];
            } else if (arr[i]%2==1) {
                oCount += arr[i];
            }
        }
        System.out.println(eCount);
        System.out.println(oCount);
    }
}
