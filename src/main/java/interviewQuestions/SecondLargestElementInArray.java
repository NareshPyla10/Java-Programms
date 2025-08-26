package interviewQuestions;

import java.util.Arrays;
import java.util.Collections;

public class SecondLargestElementInArray {
    public static void main(String[] args) {
        Integer[] arr = {1,2,3,4,5};
        Arrays.sort(arr,Collections.reverseOrder());
        System.out.println(arr[1]);
    }
}
