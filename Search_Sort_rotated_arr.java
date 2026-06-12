package sigmaDSA;



public class Search_Sort_rotated_arr {
    public static int sort(int arr[],int tar,int si,int ei){
        if(si>ei){
            return -1;
        }

        int mid = si+(ei-si)/2;
        if(arr[mid]==tar){
            return mid;
        }
        if(arr[mid]<arr[si]){
            if(arr[mid]<=tar&&tar<=arr[ei]){
               return sort(arr,tar,mid+1,ei);
            }
            else{
               return sort(arr,tar,si,mid-1);
            }
        }
        else{
            if(arr[si]<=tar&&tar<arr[mid]){
              return  sort(arr,tar,si,mid-1);
            }
            else{
              return  sort(arr,tar,mid+1,ei);
            }
        }
    }
    public static void main(String[] args) {
int arr[ ]= {9,12,23,1,2,4,7};
        System.out.println(sort(arr,0,0,6));
    }
}
