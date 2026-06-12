package sigmaDSA;

public class noOfpath_in_grid {
    public static int  ways(int arr[][],int right,int down){
        int count=0;
        if(right==arr.length-1&&down==arr[right].length-1){

            return 1;
        }
        if(right>= arr.length||down>= arr[right].length){
            return 0;
        }
       int w1= ways(arr,right+1,down);
       int w2= ways(arr,right,down+1);


  return w1+w2;
    }
    public static void main(String[] args) {
        int m=3;
        int n=3;
        int arr[][]=new int[m][n];
        System.out.println(ways(arr,0,0));
//        ways(arr,0,0);
    }
}
