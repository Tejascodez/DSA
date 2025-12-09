package Arrays;

public class Palindrome {
    public static void main(String[] args) {
        int arr[]  = {1,2,7,4,7,2,1};


        int start = 0;
        int end = arr.length- 1;
        boolean palindrome = true;



        while(start < end ){
            if(arr[start] != arr[end]){
                palindrome = false;
                break;
            }
                start++;
                end--;
        }

        System.out.println(palindrome);
    }

    
    
}
