package sigmaDSA;
//ye tota solution dega sudoku ka agar ekse jyada solution rha to sab print hoga

public class Sudoku2 {
    public static void display(int arr[][]){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }




    public static boolean issafe(int game[][],int row,int col,int digit){
        //for col
        for(int i=0;i<9;i++){
            if(game[row][i]==digit){
                return false;
            }
        }
        //for row
        for(int j=0;j<9;j++){

            if(game[j][col]==digit) {
                return false;
            }


        }
        //for grid
        int r = (row/3)*3;
        int c = (col/3)*3;
        for(int i = r;i<r+3;i++){
            for(int j=c;j<c+3;j++){
                if(game[i][j]==digit){
                    return false;
                }
            }
        }
        return true;
    }

    public static void sudoku(int game[][],int row,int col){
        if(row==9){

            System.out.println("----Sudoku-----");
            display(game);
        return;
        }
        int nextrow =row; int nextcol = col+1;
        if(nextcol==9){
            nextrow =row+1;
            nextcol=0;
        }
        if(game[row][col]!=0){
           sudoku(game,nextrow,nextcol);
           return;
        }

        for(int dig=1;dig<=9;dig++){

            if(issafe(game,row,col,dig)){
                game[row][col]=dig;
                sudoku(game,nextrow,nextcol);
                game[row][col] = 0;

            }


        }

    }
    public static void main(String[] args) {
        int sudoku[][]={
                {0,0,8,0,0,0,0,0,0},
                {4,9,0,1,5,7,0,0,2},
                {0,0,3,0,0,4,1,9,0},
                {1,8,5,0,6,0,0,2,0},
                {0,0,0,0,2,0,0,6,0},
                {9,6,0,4,0,5,3,0,0},
                {0,3,0,0,7,2,0,0,4},
                {0,4,9,0,3,0,0,5,7},
                {8,2,7,0,0,9,0,1,3}
        };

        sudoku(sudoku, 0, 0);
    }
}
