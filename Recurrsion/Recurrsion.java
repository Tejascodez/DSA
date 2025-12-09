
public class Recurrsion {


    public static void printDesc(int n){

        if(n == 1){
               System.out.println(n);
        return ;
        }
    

        printDesc(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        int n  = 10;

        printDesc(n);
    }
    
}
