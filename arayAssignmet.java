package sigmaDSA;

public class arayAssignmet {
    public static boolean duplicate(int arr[]) {
        boolean dupl = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {


                    if (arr[i] == arr[j]) {
                        dupl = true;
                }

            }
        }
        return dupl;
    }


    //2
    public static int out(int ar[],int indx){
        int arr[] = new int [ar.length];
        int nin=0;
       for(int i=indx;i<ar.length;i++){
        arr[nin]=ar[i];
        nin++;
       }
       for(int j=0;j<indx;j++){
           arr[nin]=ar[j];
           nin++;
       }
        for (int k = 0;k<arr.length;k++){
            if(indx==arr[k]){
                return indx;
            }
            System.out.println(arr[k]);
        }
        return -1;
    }



    public static void main(String[] args) {
        int arr[]={53,3,4,35,44,6,676};
        System.out.println(duplicate(arr));
        System.out.println(out(arr,5));

    }
}
