package programms;

import java.util.Arrays;

public class SmallestElementInArrayWithSorting {
    public static void main(String[] args) {
        Integer[] arr = {10,66,75,99,3,27};
        Arrays.sort(arr);
        Arrays.toString(arr);
        System.out.println(arr[0]);
    }
}
