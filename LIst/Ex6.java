
import java.util.*;

public class Ex6 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(12);
        al.add(45);
        al.add("HI");
        al.add(56);


        for( Object obj : al){
            Integer i = (Integer)obj;
            if(i>10){
                System.out.println(obj);
            }
        }
    }
    
}
