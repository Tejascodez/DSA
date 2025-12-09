import java.util.*;

public class WordLen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();


        String [] words = s.split(" ");
        int maxLen = 0;
        String longestWord = ""; 


        for(String word :  words){
            if(word.length() > maxLen){
                maxLen = word.length();
                longestWord= word;

            }
        }

        System.out.println(longestWord);



    }
}
