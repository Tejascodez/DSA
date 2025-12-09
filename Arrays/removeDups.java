import java.util.HashSet;

public class removeDups {
    
    public static void main(String[] args) {
        int arr []  = {12,23,34,53,43,43,22,22};


        HashSet<Integer> seen = new HashSet<>();

        for(int num : arr){
               seen.add(num);
            }


            System.out.println(seen);
        }


    
}
