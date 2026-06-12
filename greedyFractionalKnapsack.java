package sigmaDSA;

import java.util.*;

public class greedyFractionalKnapsack {
    public static void main(String[] args) {
        int value[]= {60,100,120};
        int weight[] ={10,20,30};
        //we have to find how many no. of each product ,put in a container of capacity 50 weight so that we get max value;
        int capacity  = 50;
        //we make 2d array to sort the ratio
        double ratio[][]= new double[value.length][2];
                //0th col -> idx,1st col-> ratio
        for(int i=0;i<value.length;i++){
            ratio[i][0]=i;
            ratio[i][1]=(double)value[i]/weight[i];
        }
        //now sort the 2d array;
        Arrays.sort(ratio,Comparator.comparingDouble(o->o[1])
        //kon sa index ka basis pr sort krna hai
        );
int maxVal=0;
for(int i = ratio.length-1;i>=0;i--){
    int idx = (int)ratio[i][0];
    if(weight[idx]<capacity){
maxVal+=value[idx];


    }
    else{

        maxVal+= capacity*ratio[i][1];
    }
    capacity-=weight[idx];
}
        System.out.println("Max Value will be "+maxVal);

    }
}
