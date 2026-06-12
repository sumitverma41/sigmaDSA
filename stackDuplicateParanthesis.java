package sigmaDSA;

import java.util.Stack;

public class stackDuplicateParanthesis {
    public static boolean validParanthesis(String str){
        Stack<Character>s = new Stack<>();
        for(int i =0;i<str.length();i++){
            if(str.charAt(i)!='('&&str.charAt(i)!='{'&&str.charAt(i)!='['&&str.charAt(i)!=')'&&str.charAt(i)!='}'&&str.charAt(i)!=']'){
                continue;
            }
          else if(str.charAt(i)=='('||str.charAt(i)=='{'||str.charAt(i)=='['){
                s.push(str.charAt(i));
            }
            else{
                if(s.isEmpty()){
                    System.out.println("invalid paranthesis");
                    return false;
                }
                if(str.charAt(i)==')'&&s.peek()=='('
                        ||str.charAt(i)=='}'&&s.peek()=='{'
                        ||str.charAt(i)==']'&&s.peek()=='['
                ){
                    s.pop();
                }
                else {
                    System.out.println("invalid paranthesis");
                    return false;
                }

            }

        }
        if(s.isEmpty()){
            System.out.println("valid paranthesis");
            return true;
        }
        else{
            System.out.println("invalid paranthesis");
        }

     return false;
    }
    public static void duplicateparanthesis(String str){
        Stack<Character>s = new Stack<>();
        if(!validParanthesis(str)){
            System.out.println("not a valid paranthesis");
            return ;
        }
        for(int i = 0;i<str.length();i++){
            if(str.charAt(i)!=')'&&str.charAt(i)!='}'&&str.charAt(i)!=']')
            s.push(str.charAt(i));
           else if(str.charAt(i)==')'||str.charAt(i)=='}'||str.charAt(i)==']'){
                int count=0;
                while(s.peek()!='('&&s.peek()!='{'&&s.peek()!='['){
                    count++;
                    s.pop();
                }
                if(count==0){
                    System.out.println("duplication exist");
                    return;
                }
                else{
                s.pop();

                }
            }

        }
        System.out.println("duplication not exist");

    }
    public static void main(String[] args) {
String str = "((2(3+2)(9+9))8)";
duplicateparanthesis(str);
    }
}
