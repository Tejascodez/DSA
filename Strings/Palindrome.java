
import java.util.*;


public class Palindrome {
    public  void isPalindrome(String s){
        char chars[] = s.toCharArray();
        int start = 0;
        int end = chars.length - 1;


        while(start<end){
            char temp = chars[start];
             chars[start] = chars[end];
             chars[end] = temp;

             start++;
             end--;
        }

        String reversed = new String(chars);

        if(s.equals(reversed)){
            System.out.println("Is a palindrome!");
        }else{
            System.out.println("Not a palindrome");
        }



    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        Palindrome palindrome = new Palindrome();

        palindrome.isPalindrome(s);
    }
    
}
