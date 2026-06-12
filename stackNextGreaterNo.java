package sigmaDSA;

import java.util.Stack;

public class stackNextGreaterNo {
    public static void nextGreater(int arr[],int newarr[]){
        Stack<Integer> s = new Stack<>();


        for(int i=arr.length-1;i>=0;i--){
            while(!s.isEmpty()&&arr[s.peek()]<=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                newarr[i]=-1;
            }
            else{

                newarr[i]=arr[s.peek()];
            }
            s.push(i);
        }
    }

    public static void main(String[] args) {
        int arr[]  = {6,8,0,1,3};
        int newarr[] = new int[arr.length];
        nextGreater(arr,newarr);
        for(int e : newarr){
            System.out.println(e);
        }
    }
}
