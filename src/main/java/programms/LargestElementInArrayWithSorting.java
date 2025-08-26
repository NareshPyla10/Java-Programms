package programms;

import java.util.Arrays;
import java.util.Collections;

public class LargestElementInArrayWithSorting {
    public static void main(String[] args) {
        Integer[] arr = {10,66,75,99,3,27};
        Arrays.sort(arr, Collections.reverseOrder());
        Arrays.toString(arr);
        System.out.println(arr[0]);
    }
}
