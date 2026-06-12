package sigmaDSA;
import java.util.*;


public class queue1stNonRepeatingString {
   static int freq[] = new int[26];
  static Queue<Character>q = new LinkedList<>();
    public static void check(String str){
        for(int i = 0;i<str.length();i++){
            freq[str.charAt(i)-'a']++;
            q.add(str.charAt(i));

        while(!q.isEmpty()&&freq[q.peek()-'a']>1) {
            q.remove();
        }
        if(q.isEmpty()){
            System.out.print(-1+" ");
        }
        else{
            System.out.print(q.peek()+" ");
        }
        }
    }
    public static void main(String[] args) {
        String str = "aabccxb";
        check(str);
    }
}
