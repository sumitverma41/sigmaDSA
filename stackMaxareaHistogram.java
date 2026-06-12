package sigmaDSA;

import java.util.Stack;

public class stackMaxareaHistogram {
    public static int maxArea(int height[]){
        int maxArea = Integer.MIN_VALUE;
        int nsl[]=new int[height.length];
        int nsr[]=new int[height.length];
        Stack<Integer> s = new Stack<>();
        //for nextsmaller right
        for(int i = height.length-1;i>=0;i--){
            while(!s.isEmpty()&&height[s.peek()]>=height[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i]=height.length;
            }
            else{
                nsr[i]=s.peek();
            }
            s.push(i);
        }

        //for nextsmaller left
        s=new Stack<>();
        for(int i = 0;i<height.length;i++){
            while(!s.isEmpty()&&height[s.peek()]>=height[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i]=-1;
            }
            else{
                nsl[i]=s.peek();
            }
            s.push(i);
        }
        for(int i=0;i<height.length;i++){
            int h= height[i];
            int w = nsr[i]-nsl[i]-1;
            maxArea=Integer.max(maxArea,h*w);
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int height[]={2,1,5,6,2,3};
        System.out.println(maxArea(height));
    }
}
