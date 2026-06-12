package sigmaDSA;

public class spiralArray {
    public static void spiral(int arr[][]){
     int stRow = 0;
     int ltRow = arr.length-1;
     int stCol =0;
     int ltCol = arr[0].length-1;
     while(stRow<ltRow && stCol<ltCol){
         //top
         for(int i =stCol;i<ltCol;i++){
             System.out.print(arr[stRow][i]+",");
         }
         //right
         for(int j=stRow;j<ltRow;j++){
             System.out.print(arr[j][ltCol]+",");
         }
         //bottom
         for(int k = ltCol;k>stCol;k--){
             //agar start col and bottom col same ho gya to ye do bar print ho jaega
             if(stRow==ltRow){
                 break;
             }
             System.out.print(arr[ltRow][k]+",");
         }
         //left
         for(int l=ltRow;l>stRow;l--){
             if(ltCol==stCol){
                 break;

             }
             System.out.print(arr[l][stCol]+",");
         }
         stRow++;
         ltRow--;
         stCol++;
         ltCol--;

     }
     }

    public static void main(String[] args) {
int arr[][] = {
        {1,2,3,12},
        {4,5,6,23},
        {7,8,9,34},
        {3,65,22,44},
        {4,2,1,5}
};
spiral(arr);
    }
}
