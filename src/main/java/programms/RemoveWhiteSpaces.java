package programms;

public class RemoveWhiteSpaces {
    public static void main(String[] args) {
        String word = "A u  t o m a t i on";
        String result = word.replaceAll("\\s+","");
        System.out.println(result);
    }
}
