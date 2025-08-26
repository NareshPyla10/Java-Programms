package programms;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MergeTwoSortedArrays {
    public static void main(String[] args) {
        int[] arr1 = {99,50,7,69};
        int[] arr2 = {71,43,10};

        int arr3_length = arr1.length+arr2.length;

        int[] arr3 = new int[arr3_length];

        for (int i=0;i<arr1.length;i++){
            arr3[i] = arr1[i];
        }

        for (int i=0;i<arr2.length;i++){
            arr3[arr1.length + i] = arr2[i];
        }

        System.out.println("Before sorting: ");
        for (int i=0;i<arr3_length;i++){
            System.out.print(arr3[i]+ " ");
        }


        System.out.println();
        Arrays.sort(arr3);
        System.out.println(Arrays.toString(arr3));

    }
}
