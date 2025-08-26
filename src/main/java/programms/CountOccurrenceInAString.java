package programms;

import java.util.HashMap;
import java.util.Map;

public class CountOccurrenceInAString {
    public static void getCount(String name){
        Map<Character,Integer> charMap = new HashMap<>();
        char[] word = name.toCharArray();

        for (char c:word){
            if(charMap.containsKey(c)){
                charMap.put(c,charMap.get(c)+1);
            }else{
                charMap.put(c,1);
            }
        }

        System.out.println(name + " : "+ charMap);
    }

    public static void main(String[] args) {
        getCount("naresh");
    }
}
