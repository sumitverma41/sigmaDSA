package sigmaDSA;




public class nQueens {
  public static void display(char arr[][]){
      for(int i=0;i<arr.length;i++){
          for(int j=0;j<arr[i].length;j++){
              System.out.print(arr[i][j]+" ");
          }
          System.out.println();
      }
  }

  public static boolean issafe(char arr[][],int row,int col){
      //for upper
      for(int i=row-1;i>=0;i--){
          if(arr[i][col]=='Q'){
              return false;
          }
      }
      //check left upper diagonal  niche wala nahi kyoki uper se niche to Q av bhar hi rhe hai to niche kyo hi dekhna;
      for(int i=row-1 , j=col-1;j>=0&&i>=0;i--,j-- ){
          if(arr[i][j]=='Q'){
              return false;
          }
      }
      for(int i=row-1,j=col+1;i>=0&&j<arr[i].length;i--,j++){
          if(arr[i][j]=='Q'){
              return false;
          }
      }
      return true;
  }

  public static void nqueens(char arr[][],int row){
      if(row==arr.length){
          System.out.println("------Ways-------");
          display(arr);
          return;
      }

      for(int i=0;i<arr.length;i++){

          if(issafe(arr,row,i)){
              arr[row][i]= 'Q';
              nqueens( arr,row+1);
              arr[row][i]='X';
          }

      }
  }
    public static void main(String[] args) {
      int n=4;
      char arr[][]=new char[n][n];
      for(int i=0;i<n;i++){
          for(int j=0;j<n;j++){
              arr[i][j]='X';
          }
      }
      nqueens(arr,0);


    }
}
