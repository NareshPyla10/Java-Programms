package programms;

public class CountSingleCharacter {
    public static void main(String[] args) {
        String word = "Automationaaaaa".toLowerCase();

        char ch = 'a';
        int count = 0;

        for (char c : word.toCharArray()){
            if(ch==c)count++;
        }
        System.out.println(count);

    }
}
