package sigmaDSA;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class graphBellemanFord {
    static class Edge {
        int ver;
        int edg;
        int wt;

        Edge(int ver, int edg, int wt) {
            this.ver = ver;
            this.edg = edg;
            this.wt = wt;
        }
    }

        static void creategraph(ArrayList<Edge>arr[]){
            for(int i=0;i<arr.length;i++){
                arr[i] = new ArrayList<>();

            }
            arr[0].add(new Edge(0,1,2));
            arr[0].add(new Edge(0,2,4));

            arr[1].add(new Edge(1,2,-4));

            arr[2].add(new Edge(2,3,2));

            arr[3].add(new Edge(3,4,4));

            arr[4].add(new Edge(4,1,-1));

        }

        public static void bellman(ArrayList<Edge>arr[],int src){
            int dist[]=new int [arr.length];
            for(int i=0;i<dist.length;i++){
                if(i!=src){
                    dist[i]=Integer.MAX_VALUE;
                }
            }


            for(int i=0;i<arr.length-1;i++){//loop for vertex-1
                for(int j=0;j<arr.length;j++){
                    for(int k=0;k<arr[j].size();k++){
                        Edge e = arr[j].get(k);

                        if(dist[e.ver]!=Integer.MAX_VALUE&&dist[e.ver]+e.wt<dist[e.edg]){
                            dist[e.edg]=dist[e.ver]+e.wt;
                        }

                    }
                }

            }


            for(int i=0;i<dist.length;i++){
                System.out.print(dist[i]+" ");
            }
            System.out.println();
        }




    public static void main(String[] args) {
        ArrayList<Edge>arr[] = new ArrayList[5];

        creategraph(arr);
        bellman(arr,0);
    }
}
