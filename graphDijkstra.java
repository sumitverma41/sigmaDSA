package sigmaDSA;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class graphDijkstra {
    static class Edge{
        int ver;
        int edg;
        int weight;

        Edge(int v,int e,int w){
            this.ver= v;
            this.edg = e;
            this.weight = w;
        }

    }

    static void createGraph(ArrayList<Edge> arr[]){
        for(int i=0;i<arr.length;i++){
            arr[i]=new ArrayList<>();

        }
        arr[0].add(new Edge(0,1,2));
        arr[0].add(new Edge(0,2,4));

        arr[1].add(new Edge(1,3,7));
        arr[1].add(new Edge(1,2,1));

        arr[2].add(new Edge(2,4,3));

        arr[3].add(new Edge(3,5,1));

        arr[4].add(new Edge(4,3,2));
        arr[4].add(new Edge(4,5,5));
    }
    static class Pair implements Comparable<Pair>{//store path with edge and stored in priorityqueue on basis of path(inc order)
        int n;
        int path;
        public Pair(int n,int path){
            this.n = n;
            this.path = path;
        }

        public int compareTo(Pair p2){
            return this.path-p2.path;
        }

    }

    public static void dijkstra(ArrayList<Edge>arr[],int src){
        int dist[] = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            if(i!=src){
                dist[i] = Integer.MAX_VALUE;
            }
        }
        boolean vis[] = new boolean[arr.length];
        PriorityQueue<Pair>pq = new PriorityQueue<>();
        pq.add(new Pair(src,0));
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if(!vis[curr.n]){
                vis[curr.n]=true;
                for(int i=0;i<arr[curr.n].size();i++){
                    Edge e  = arr[curr.n].get(i);
                    int u=e.ver;
                    int v = e.edg;
                    int wt = e.weight;

                    if(dist[u]+wt<dist[v]){
                        dist[v] = dist[u]+wt;
                        pq.add(new Pair(v,dist[v]));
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
        int v=6;
        ArrayList<Edge> e[] = new ArrayList[v];

        createGraph(e);
        dijkstra(e,0);
    }
    
}
