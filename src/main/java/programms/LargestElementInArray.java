package programms;

public class LargestElementInArray {
    public static void main(String[] args) {
        int[] arr = {10,66,75,99,3,27};
        int max = arr[0];

        for (int i=0;i<arr.length;i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }

        System.out.println(max);
    }
}
