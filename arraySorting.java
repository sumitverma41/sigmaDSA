package sigmaDSA;
import java.util.Arrays;
public class arraySorting {
    public static void bubbSort(int arr[]){
        for(int i = 0;i<arr.length-1;i++){
            for(int j = 0;j<arr.length-1-i;j++){
                int temp;
                if(arr[j]>arr[j+1]){
                    temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }


            }
        }
    }


    public static void insertionSort(int arr[]){

        for(int i =1 ;i<arr.length;i++){
            int curr =arr[i];
            int prev = i-1;
           while(prev>=0&&arr[prev]>curr){
               arr[prev+1]=arr[prev];
               prev--;
            }
           arr[prev+1]=curr;

        }
    }

    public static void main(String[] args) {

        int val[] = {2,4,3,2,4,75,4,3};
//        bubbSort(val);
//        insertionSort(val);
//        for(int i=0;i<val.length;i++){
//            System.out.println(val[i]);
//        }



//        inbuilt function for increasing shorting==>but first we have to import Array from util;
        //for decreasing shorting we have to use collections also;
        Arrays.sort(val,0,6);
        for(int i=0;i<val.length;i++){
            System.out.println(val[i]);
        }

    }

}
