package sigmaDSA;

import java.util.Stack;

public class stackValidParanthesis {
    public static void validParanthesis(String str){
        Stack<Character>s = new Stack<>();
        for(int i =0;i<str.length();i++){

            if(str.charAt(i)=='('||str.charAt(i)=='{'||str.charAt(i)=='['){
                s.push(str.charAt(i));
            }
            else{
                if(s.isEmpty()){
                    System.out.println("invalid paranthesis");
                    return;
                }
                if(str.charAt(i)==')'&&s.peek()=='('
                  ||str.charAt(i)=='}'&&s.peek()=='{'
                        ||str.charAt(i)==']'&&s.peek()=='['
                ){
                    s.pop();
                }
                else {
                    System.out.println("invalid paranthesis");
                    return;
                }

            }

        }
        if(s.isEmpty()){
            System.out.println("valid paranthesis");
        }
        else{
            System.out.println("invalid paranthesis");
        }


    }

    public static void main(String[] args) {
        String str = "(((({}))))";
        validParanthesis(str);
    }
}
