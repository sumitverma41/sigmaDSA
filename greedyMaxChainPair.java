package sigmaDSA;

import java.util.Arrays;
import java.util.Comparator;

public class greedyMaxChainPair {
    public static void main(String[] args) {
        int pairs[][] = {{5, 24}, {39, 60}, {5, 28}, {27, 40}, {50, 90}};
//first sort the array;
        Arrays.sort(pairs, Comparator.comparingDouble(o->o[1]));
        int point=0;
        System.out.println("("+pairs[point][0]+","+pairs[point][1]+")");
        for(int i=1;i<pairs.length;i++){
            if(pairs[i][0]>=pairs[point][1]){
                System.out.println("("+pairs[i][0]+","+pairs[i][1]+")");
                point=i;
            }
        }
    }
}