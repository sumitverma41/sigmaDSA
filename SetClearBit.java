package sigmaDSA;

import org.w3c.dom.ls.LSOutput;

public class SetClearBit {
//    set ith bit to 1;
    public static int setBit (int n ,int i){
        int pos = 1<<i;
        return pos|n;
    }
    //clear ith bit to 0;
    public static int clearBit(int n ,int i){
        int pos = ~(1<<i);
        return pos&n;
    }

    public static int updateBit(int n,int i,int newBit){
        if(newBit==0){
            return clearBit(n,i);
        }
        else{
            return setBit(n,i);
        }
    }

    public static void main(String[] args) {

    }
}
