package interviewQuestions;

public class CountConsonants {
    public static void main(String[] args) {
        String word = "we are learning java".toLowerCase();
        int count =0;

        for (int i=0;i<word.length();i++){
            if(word.charAt(i)>='a' && word.charAt(i)<='z')
                count++;
        }
        System.out.println(count);
    }
}
