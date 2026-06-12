package sigmaDSA;
import java.util.*;
public class maxSubarray {
    public static void subArray(int arr[]){
        int sum =0;
        int big=Integer.MIN_VALUE;
        for (int i  = 0;i< arr.length;i++){
            for(int j=i;j<arr.length;j++){
                for(int k = i;k<=j;k++){
                    sum+=arr[k];
                    System.out.print(arr[k]+" ");
                }
                System.out.println("\t"+sum);


                if(big<sum){
                    big=sum;
                }
                sum=0;
            }
            System.out.println();

        }
        System.out.println("sum of biggest sub array is " +big);
    }
    public static void main(String[] args) {
        int arr[] = {-34,65,42,-4,34,45};
subArray(arr);
    }
}
