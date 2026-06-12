package sigmaDSA;

import java.util.Stack;

public class stackReverseString {
    public static StringBuilder reverse(String str){
        Stack<Character> s = new Stack<>();
       for(int i = 0;i<str.length();i++){
           s.push(str.charAt(i));

       }
       StringBuilder sb =new StringBuilder("");
       while(!s.isEmpty()){
           sb.append(s.pop());
       }
       return sb;
    }
    public static void main(String[] args) {

        String str = "hello";
        System.out.println(reverse(str));;
    }
}
