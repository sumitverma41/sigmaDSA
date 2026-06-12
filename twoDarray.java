package sigmaDSA;
import java.util.Scanner;
public class twoDarray {
    public static void large(int arr[][]){
        int max = Integer.MIN_VALUE;
        int xpos=0;
        int ypos=0;
        for(int i = 0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
               if(max<arr[i][j]){
                   max = arr[i][j];
                   xpos = i;
                   ypos =j;
               }
            }
        }
        System.out.println("max value in matrix is "+max);
        System.out.println("and its place is ("+xpos+","+ypos+")" );
    }

    public static void main(String[] args) {
     Scanner sc = new Scanner (System.in);
     int arr[][]=new int[3][3];
     for(int i =0;i<arr.length;i++){
         for(int j=0;j<arr[i].length;j++){
             arr[i][j]=sc.nextInt();
         }
     }
        large(arr);
    }
}
