package sigmaDSA;

public class quickSort {
    public static void quick(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }

        int partision =partition(arr,si,ei);
        quick(arr,si,partision-1);
        quick(arr,partision+1,ei);

    }
    public static int partition(int arr[],int si,int ei){
        int pivot = arr[ei];
        int i = si-1;
        for(int j=si;j<ei;j++){
            if(arr[j]<=pivot){
                i++;
                int temp = arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }

        }
        i++;
        int temp=arr[ei];
        arr[ei]=arr[i];
        arr[i]=temp;
        return i;
    }
    public static void main(String[] args) {
int arr[]={3,24,4,6,45,2};
        quick(arr,0,arr.length-1);
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
