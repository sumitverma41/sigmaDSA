package sigmaDSA;

import java.util.Stack;

public class stackReverse {
    public static void pushAtBottom(Stack<Integer>s , int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int relode =  s.pop();
        pushAtBottom(s,data);
        s.push(relode);
    }
    public static void reverse(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }
        int data = s.pop();
        reverse(s);
        pushAtBottom(s,data);
    }
    public static void main(String[] args) {
   Stack<Integer>s = new Stack<>();
   s.push(34);
        s.push(32);
        s.push(7);
        s.push(54);
        s.push(4);
        reverse(s);
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
     }
}
