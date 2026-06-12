package sigmaDSA;
//note only for shorted array
public class staircaseSearch {
    public static boolean stair(int arr[][],int key) {

        int y = arr[0].length - 1;
        int x = 0;
        while (y >= 0 && x < arr.length) {
            if (key > arr[x][y]) {
                x++;
            }
            else if (key < arr[x][y]) {
                y--;
            }
           else if (key == arr[x][y]) {
                System.out.println("matching index "+y+","+x);
                return true;
            }

        }
        System.out.println("not matching element");
        return false;
    }
    public static void main(String[] args) {
        int arr[][]={
                {12,32,45,71},
                {13,45,54,87},
                {17,65,66,89},
                {21,70,74,90}
        };
        System.out.println(stair(arr,45));
    }
}
