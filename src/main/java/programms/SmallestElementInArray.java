package programms;

public class SmallestElementInArray {
    public static void main(String[] args) {
        int[] arr = {10,66,75,99,3,27};
        int min = arr[0];

        for (int i=0;i<arr.length;i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }

        System.out.println(min);
    }
}
