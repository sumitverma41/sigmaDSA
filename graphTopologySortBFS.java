package sigmaDSA;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class graphTopologySortBFS {
    static class Edge{
        int src;
        int dest;
        public Edge(int src,int dest){
            this.src = src;
            this.dest = dest;
        }

    }

    static void creategraph(ArrayList<Edge>graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        graph[2].add(new Edge(2,3) );

        graph[3].add(new Edge(3,1) );

        graph[4].add(new Edge(4,0) );
        graph[4].add(new Edge(4,1) );

        graph[5].add(new Edge(5,0) );
        graph[5].add(new Edge(5,2) );
    }
    public static void calcIndeg(ArrayList<Edge>graph[],int indeg[]){
        for (int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].size();j++){
                 indeg[graph[i].get(j).dest]++;
            }
        }
    }

    public static void toSort(ArrayList<Edge>graph[]){
        int indeg[]=new int [graph.length];
        calcIndeg(graph,indeg);
Queue<Integer> q = new LinkedList<>();
    for(int i=0;i<graph.length;i++){
        if(indeg[i]==0){
            q.add(i);
        }
    }
    while(!q.isEmpty()){
        int curr = q.remove();
        System.out.println(curr);    // topological sort
        for(int i=0;i<graph[curr].size();i++){
            indeg[graph[curr].get(i).dest]--;
            if(indeg[graph[curr].get(i).dest]==0){
                q.add(graph[curr].get(i).dest);
            }
        }

    }
        System.out.println();
    }

    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge>arr[] = new ArrayList[V];
        creategraph(arr);


        toSort(arr);
    }


}
