package programms;

public class CountSingleCharacterOccurance {
    public static void main(String[] args) {
        String word = "Java programming java oops";
        word.toLowerCase();
        int count = 0;
        char letter = 'a';

        for(int i=0;i<word.length();i++){
           if(letter == word.charAt(i)){
               count++;
           }
        }


        System.out.println("a count is: "+ count);
    }
}
