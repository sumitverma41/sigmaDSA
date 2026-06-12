package sigmaDSA;

import java.util.HashMap;

public class hashMapMaxSubarrayLength0 {
    public static void main(String[] args) {
        HashMap<Integer,Integer>hm = new HashMap<>();

        int arr[] = {15,-1,-10,-3,-1,1,1,1,1,5,5,10,23};
        int sum=0;
        int length=0;
        hm.put(0,-1);//if 0th index bhi include hai subarray me to;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(!hm.containsKey(sum)){
                hm.put(sum,i);
            }
            else{
               length =Integer.max(length,i-hm.get(sum));
            }
        }
        System.out.println("max length of subarray whose sum is 0 is "+length);
    }
}
