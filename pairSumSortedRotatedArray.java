package sigmaDSA;

public class pairSumSortedRotatedArray {
public static void Pointsort(int arr[],int sdx,int ldx,int target){
    int size = arr.length;
    while(ldx!=sdx){
        if(arr[sdx]+arr[ldx]==target){
            System.out.println(arr[sdx]+","+arr[ldx]);

            //ye yha itna bra if else ke jagah sidha ldx = (size+ldx-1)%size kr skta hai
            if((ldx-1)%size==-1){
                ldx=size-1;
            }
            else{
                ldx=  (ldx-1)%size;
            }
            sdx=(sdx+1)%size;


        }
       else if(arr[sdx]+arr[ldx]>target){
           if((ldx-1)%size==-1){
               ldx=size-1;
           }
           else{
             ldx=  (ldx-1)%size;
           }

        }
       else{
           sdx=(sdx+1)%size;
        }


    }
}
    public static void main(String[] args) {
        int arr[]= {16,17,2,4,7,8};
        int sdx=1;
        int ldx=0;
       while(arr[sdx]>arr[ldx]){
           sdx++;
           ldx++;
       }

       Pointsort(arr,sdx,ldx,10);


    }
}
