package sigmaDSA;

public class triesLongestWordWithAllPrefix {


    static class createTries {
     createTries child[] = new createTries[36];
        boolean eow = false;

        createTries() {
            for (int i = 0; i < child.length; i++) {
                child[i] = null;
            }
        }
    }
    public static createTries root = new createTries();
    public static void insert(String str){
        createTries curr = root;
        for(int i=0;i<str.length();i++){
            int idx = str.charAt(i)-'a';
            if(curr.child[idx]==null){
                curr.child[idx] = new createTries();
            }
            curr = curr.child[idx];
        }
        curr.eow = true;

    }

    public static String longPre(StringBuilder temp,String finalans,createTries root){

         if(root==null){
             return "";
         }
        for(int i=0;i<26;i++){
            if(root.child[i]!=null&&root.child[i].eow==true){
                char ch = (char) (i+'a');
                temp.append(ch);
                if(finalans.length()<temp.length()){
                    finalans = temp.toString();
                }
               finalans = longPre(temp,finalans,root.child[i]);
                temp.deleteCharAt(temp.length()-1);
            }
        }
        return finalans;
    }

    public static void main(String[] args) {
        String arr[] = {"a","banana","app","appl","ap","apply","apple"};
        for(int i=0;i<arr.length;i++){
            insert(arr[i]);
        }
        System.out.println(longPre(new StringBuilder(""),"",root));
    }
}
