package Arrays;
import java.util.*;
public class Max {
    public static void main(String[] args) {
        int arr[] = {23,20,10,2,30,4,7};

        int max = arr[0];

        for(int i = 1; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        System.out.print("Maximum Element " +max);
    }
    
}
