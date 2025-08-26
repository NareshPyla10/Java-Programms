package programms;

import java.util.Arrays;
import java.util.Collections;

public class SortAnArray {
    public static void main(String[] args) {
        // sorting from ascending to descending
        int[] arr = {10,27,3,11,18};
        Arrays.sort(arr);
        System.out.println("printing the ascending order array");
        System.out.println(Arrays.toString(arr));

        System.out.println(">>>>>>>>>>>>>>");
        //sorting from descending to ascending
        Integer[] arr1 = {10,27,3,11,18};
        Arrays.sort(arr1,Collections.reverseOrder());
        System.out.println("printing the descending order array");
        System.out.println(Arrays.toString(arr1));
    }
}
