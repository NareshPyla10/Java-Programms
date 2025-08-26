package interviewQuestions;

public class CountOfVAndC {
    public static void main(String[] args) {
        String str = "We are learning Java".toLowerCase();
        int count = 0;
        int vCount =0;
        int cCount =0;

        for (int i=0;i<str.length();i++){
            if(str.charAt(i) !=' '){
                count++;
            }
            if (str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o' || str.charAt(i)=='u') {
                vCount++;
            } else if (str.charAt(i)>='a' && str.charAt(i)<='z') {
                cCount++;
            }
        }

        System.out.println("Characters (without spaces): " + count);
        System.out.println("Vowels: " + vCount);
        System.out.println("Consonants: " + cCount);
    }
}
