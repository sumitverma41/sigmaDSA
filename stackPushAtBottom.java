package sigmaDSA;
import java.util.*;


public class stackPushAtBottom {
   public static void pushAtBottom(Stack<Integer>s , int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
       int relode =  s.pop();
        pushAtBottom(s,data);
        s.push(relode);
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(34);
        s.push(3);
        s.push(4);
        s.push(354);
        pushAtBottom(s,44);
        while (!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
}
