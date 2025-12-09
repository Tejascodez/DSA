package Exception;

public class EX1 {

    public static void main(String[] args) {
        System.out.println("Main started");

        int a =10;
        int b = 0;

        EX1 e1 = null;

        int[] arr = {10,20,30};
        String s  ="Arjun";

        try{
            // System.out.print(a/b);  -->  AE
            // System.out.println(e1.num)
            // System.out.println(arr[7]); -->AIOOBE
            // System.out.println(s.charAt(13)); --> SIOOBE
        }catch(ArithmeticException e){
            System.out.println(e);
            System.out.println("Due to Number is Divisble by 0");
        }catch(NullPointerException n){
            System.out.println("Object is Not Created");
        }catch(ArrayIndexOutOfBoundsException ar){
            System.out.println("Index >= size / Index<0");
        }catch(Exception e){
            System.out.println("Exception is Occured");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        System.out.println("Main End");
    }
    
}
