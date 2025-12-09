
import java.util.*;

public class ReverseString {

    public void isReverse(String s) {
        char[] chars = s.toCharArray(); // Convert string to char array
        int start = 0;
        int end = chars.length - 1;

        while (start < end) {
            // Swap characters
            char temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;


            start++;
            end--;
        }

        // Convert char array back to string
        String Reversed = new String(chars);
        System.out.println(Reversed);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        ReverseString obj = new ReverseString();
        obj.isReverse(s);
    }
}
