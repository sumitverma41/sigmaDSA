package sigmaDSA;

public class binarySearch {
    public static int bs(int arr[],int key){
        int st=0;
        int lt = arr.length-1;
        while(st<=lt){
            int mid = (st+lt)/2;
            if(arr[mid] == key){
                System.out.println("found");
                return mid;
            }
            else if(arr[mid]>key){
                lt=mid-1;
            }
            else{
                st=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,54,65,76,87,98,99};

        System.out.println("index is "+ bs(arr,87));

    }
}
