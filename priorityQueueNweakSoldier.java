package sigmaDSA;


import java.util.PriorityQueue;

public class priorityQueueNweakSoldier {
static class NWeakS implements Comparable<NWeakS>{
    int idx;
    int soldier;
    NWeakS(int idx,int soldier){
        this.soldier=soldier;
        this.idx = idx;
    }
    public int compareTo(NWeakS s){
        if(this.soldier==s.soldier){
            return this.idx-s.idx;
        }
        else{
            return this.soldier-s.soldier;
        }
    }
}

    public static void main(String[] args) {
        int arr [][] = {
                {1,0,0,0},
                {1,1,1,1},
                {1,0,0,0},
                {1,0,0,0}
        };
        int k = 2;
        PriorityQueue<NWeakS>pq = new PriorityQueue<>();
        for(int i=0;i<arr.length;i++){
            int count = 0;
            for(int j=0;j<arr[i].length;j++){
                count+= arr[i][j]==1?1:0;

            }
            pq.add( new NWeakS(i,count));
        }

       for(int i=0;i<k;i++){
           System.out.println("the "+ (i+1) +" weakest soldier is row-> "+pq.remove().idx);
       }
    }

}
