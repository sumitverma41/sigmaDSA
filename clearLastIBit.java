package sigmaDSA;
import java.util.*;
public class clearLastIBit {
    public static int newInt(int n,int i){
        // -1 in bit==> 1111111...   because 2's complement of -1 is this;also we can take(~0);
        int pos = (-1)<<i;
        return n&pos;
    }
    public static int rangeClear(int n,int i,int j){
//        i and j ke range tak clear krna hai means 0 likhna hai;
        //phle to sara bit 1 kar diye by (~0) and then  j+1 tak pura 0 kar diye
        int a = (~0)<<(j+1);
        //i tak 1 kar diye kyoki ham 111 ko  2^3-1 bhi to likh skte hai;
        int b = (1<<i)-1;
        int finalPos = a|b;
        return n&finalPos;

    }
    public static void main(String[] args) {

    }
}
