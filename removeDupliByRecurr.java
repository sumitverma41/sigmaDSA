package sigmaDSA;

public class removeDupliByRecurr {
    public static void dupli(String str,int idx,StringBuilder strin,boolean bool[]){
        if(idx==str.length()){
            System.out.println(strin);
            return;
        }
        if(bool[str.charAt(idx)-'a']==true){
           dupli(str,idx+1,strin,bool);
        }
        else{
            bool[str.charAt(idx)-'a']=true;
            strin.append(str.charAt(idx));
            dupli(str,idx+1,strin,bool);
        }
    }
    public static void main(String[] args) {
    String ok  = "dsdklsebifovcskssk";
    dupli(ok,0,new StringBuilder(""),new boolean[26]);
    }

}
