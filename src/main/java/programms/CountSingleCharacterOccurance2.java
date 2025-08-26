package programms;

public class CountSingleCharacterOccurance2 {
    public static void main(String[] args) {
        String word = "Java programming java oops";
        word = word.toLowerCase();
        int totalLength = word.length();
        int removingElement = word.replace("a","").length();

        int count = totalLength-removingElement;
        System.out.println("The count of the length char is: "+count);
    }
}
