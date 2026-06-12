package sigmaDSA;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;


public class hashMapMajorityElement {
    public static void main(String[] args) {
        HashMap<Integer,Integer>me = new HashMap<>();
        int arr[] = {3,4,3,3,4,4,7,5,8};
        for(int i=0;i<arr.length;i++){
//            if(!me.containsKey(arr[i])){
//                me.put(arr[i],1);
//            }
//            else{
//          me.put(arr[i],me.get(arr[i])+1);
//
//            }

            //OR
            me.put(arr[i],me.getOrDefault(arr[i],0)+1);
        }
        System.out.println(me);
        Set<Integer> iter = me.keySet();

        for(Integer i : iter){
            if(me.get(i)>=arr.length/3){
                System.out.println(i+" have equal or more than (arrlength/3) freq.");
            }
        }

    }
}
