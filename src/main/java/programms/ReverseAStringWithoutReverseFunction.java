package programms;

public class ReverseAStringWithoutReverseFunction {
    public static void main(String[] args) {
        String word = "hello";
        String emptyWord = "";

        for (int i= word.length()-1;i>=0;i--){
            char ch = word.charAt(i);
            emptyWord += ch + "";
            //System.out.println(ch);
        }
        System.out.println(emptyWord);
    }
}
