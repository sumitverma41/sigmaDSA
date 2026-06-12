package sigmaDSA;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class graphAdjacency {
    static class edges{
        int ver;
        int edge;
        int weight;
        public edges(int ver,int edge,int weight){
            this.ver=ver;
            this.edge = edge;
            this.weight = weight;
        }
//        public static void BFS(ArrayList<edges>[]graph){
//            Queue<Integer> que = new LinkedList<>();
//            que.add(0);
//
//            boolean visited[]=new boolean[5];
//            while(!que.isEmpty()){
//                int curr = que.remove();
//                if(visited[curr]==false){
//                    visited[curr]=true;
//                    System.out.print(curr+" ");
//
//                for(int i=0;i<graph[curr].size();i++){
//                    que.add(graph[curr].get(i).edge);
//                }
//                }
//            }

        //we use utility function (helper function) because this can't traverse disconnected graph;
//        }

public static void BFS(ArrayList<edges>[]graph){
    boolean vis[]=new boolean[5];
   for(int i=0;i<graph.length;i++){
       if(!vis[i]){
           BFSutil(graph,vis,i);
       }
   }

}
                public static void BFSutil(ArrayList<edges>[]graph,boolean vis[],int start){
            Queue<Integer> que = new LinkedList<>();
            que.add(start);


            while(!que.isEmpty()){
                int curr = que.remove();
                if(vis[curr]==false){
                    vis[curr]=true;
                    System.out.print(curr+" ");

                  for(int i=0;i<graph[curr].size();i++){
                    que.add(graph[curr].get(i).edge);
                   }
                }
            }
        }
//        public static void DFS(ArrayList<edges>[]graph,int curr,boolean vis[]){
//            System.out.print(curr+" ");
//            vis[curr]=true;
//            for(int i=0;i<graph[curr].size();i++){
//                edges e = graph[curr].get(i);
//                if(!vis[e.edge]){
//                    DFS(graph,e.edge,vis);
//                }
//            }
//         same DFS traversal me isse mera disconnected graph nhi travel ho paega
//        }

        public static void DFS(ArrayList<edges>[]graph,int curr,boolean vis[]){
            for (int i =0;i<graph.length;i++){
                if(!vis[i]){
                    DFSutil(graph,i,vis);
                }
            }
        }
        public static void DFSutil(ArrayList<edges>[]graph,int curr ,boolean vis[]){
            System.out.print(curr+" ");
            vis[curr]=true;
            for(int i=0;i<graph[curr].size();i++){
                edges e = graph[curr].get(i);
                if(!vis[e.edge]){
                    DFSutil(graph,e.edge,vis);
                }
            }

        }
        public static boolean srcTodest(ArrayList<edges>[]graph,int src,int dest,boolean vis[] ){
            if(src==dest){

                return true;
            }
            vis[src]=true;
            for(int i = 0;i<graph[src].size();i++){
                edges e  = graph[src].get(i);
                if(!vis[e.edge]&&srcTodest(graph,e.edge,dest,vis)){

                    return true;
                }

            }
            return false;
        }

    }


    public static void main(String[] args) {
        int v = 5;
        ArrayList<edges> [] arr= new ArrayList[v];
//      like  int ar[]  =new int[2];
        for(int i =0;i<v;i++){
            arr[i] = new ArrayList<>();
        }
        //for vertex 0;
        arr[0].add(new edges(0,1,5));

        //for vertex 1;
        arr[1].add(new edges(1,0,5));
        arr[1].add(new edges(1,2,1));
        arr[1].add(new edges(1,3,3));
        //for vrtex2
        arr[2].add(new edges(2,1,1));
        arr[2].add(new edges(2,3,1));
        arr[2].add(new edges(2,4,2));
//        for vertex 3
        arr[3].add(new edges(3,1,3));
        arr[3].add(new edges(3,2,1));
//        for vertex 4
        arr[4].add(new edges(4,2,2));



//        let we want neighbour of 2

        for(int i=0;i<arr[2].size();i++){
            edges  e  = arr[2].get(i);
//            System.out.println(e.edge);
        }

        edges.BFS(arr);

        System.out.println();
        boolean b[]=new boolean[v];
//        System.out.println(edges.srcTodest(arr,0,4,b));
edges.DFS(arr,0,b);
    }
}
