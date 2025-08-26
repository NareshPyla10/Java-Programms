package programms;

import java.util.Arrays;
import java.util.Collections;

public class SecondLargest {
    public static void main(String[] args) {
        Integer[] arr = {10,27,18,3,17,58};

        Arrays.sort(arr,Collections.reverseOrder());
        System.out.println(arr[1]);
    }


}
