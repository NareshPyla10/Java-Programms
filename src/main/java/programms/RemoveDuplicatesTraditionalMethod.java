package programms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveDuplicatesTraditionalMethod {
    public static void main(String[] args) {
        Integer[] list = {2,9,7,3,2,11,3,2};
        List<Integer> updatedList = new ArrayList<>();
        for (Integer data : list){
            if(!updatedList.contains(data)){
                updatedList.add(data);
            }
        }

        System.out.println(updatedList);
    }
}
