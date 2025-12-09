import java.util.*;


public class CountCV {

    public static void countVowelsConsonants(String s){
        int vowels = 0;
        int consonants = 0;

        String lc = s.toLowerCase();

        for(int i = 0; i<lc.length();i++){
            char ch = s.charAt(i);

            if(ch >= 'a' && ch <= 'z'){
                    if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                        vowels++;
                    }else{
                        consonants++;
                    }
            }
        }

        System.out.println("No. of Vowels :" + vowels);
        System.out.println("No. of consonants :" + consonants);


    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        countVowelsConsonants(s);
        

    }
}
