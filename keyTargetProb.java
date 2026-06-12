package sigmaDSA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class keyTargetProb {
    public static int num(ArrayList<Integer> arr,int key){
        int count=0;
        ArrayList<Integer> nkey = new ArrayList<>();
        for(int i=0;i<arr.size()-1;i++){
            if(key==arr.get(i)){
                nkey.add(arr.get(i+1));
            }
        }
        Collections.sort(nkey);
        int res = nkey.get(0);
        int currfreq=1;
        int freq=1;
        for(int i=1;i<nkey.size();i++){
            if(nkey.get(i-1)==nkey.get(i)){
                currfreq++;
            }

           else{
               freq=currfreq;
               currfreq=1;

            }
           if(currfreq>freq){
               res=nkey.get(i);
           }
        }
        return res;
    }
    public static void main(String[] args) {

    }
}
