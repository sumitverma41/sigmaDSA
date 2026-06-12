package sigmaDSA;

import java.util.Arrays;

//here we have to given pairs of deadline time and profit for completion
//we have to find max profit that i can earn
//each work completion takes 1 time;
public class greedyJobScheduling {
    public static void main(String[] args) {

        int pair[][]= {{4,20},{1,10},{2,40},{2,30},{2,10},{5,20},{3,25}};
        Arrays.sort(pair, (a,b)->b[0]-a[0]);
        int hourstaken =0;
        int maxProfit=0;


        int maxtime = 0;
        for(int j=0;j<pair.length;j++){
            maxtime= Integer.max(maxtime,pair[j][0]);
        }

        int arr[]= new int[maxtime+1];



        for(int i=0;i<pair.length;i++){

                  for(int d =pair[i][0];d>0;d--){
                      if(arr[d]==0){
                          arr[d]=1 ;//we can use fill 1 to mark as filled
                          maxProfit+=pair[i][1];
                          break;
                      }
                  }
              }

        System.out.println("max profit "+maxProfit);
        }

    }

