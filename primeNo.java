package sigmaDSA;
import java.util.*;
public class primeNo {
    public static boolean prime(int a){
        boolean isPrime=false;
        for(int i =2 ; i<Math.sqrt(a);i++){
            if(a%i!=0){
                
               return true;
            }
        }
      return isPrime;
    }
    public static void main(String[] args) {

        System.out.println(prime(5));
    }
}
