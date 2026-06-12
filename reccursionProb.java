package sigmaDSA;

public class reccursionProb {
    public static void prob1(int arr[],int idx,int key){
        if(idx==arr.length){
            return;
        }
        if(arr[idx]==key){
            System.out.println(idx);
            prob1(arr,idx+1,key);
        }
        else{
            prob1(arr,idx+1,key);
        }

    }
    public static void main(String[] args) {
    int arr [ ]= {1,4,5,4,3,3,4,4,3,4,3};
    prob1(arr,0,4);
    }
}
