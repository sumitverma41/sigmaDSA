package sigmaDSA;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class graphCycleDetection {
    static class edges {
        int ver;
        int edge;
        int weight;

        public edges(int ver, int edge, int weight) {
            this.ver = ver;
            this.edge = edge;
            this.weight = weight;
        }

    }

    public static boolean detectCycle(ArrayList<edges>[]graph){
        boolean vis[]= new boolean[graph.length];
        for(int i =0;i<graph.length;i++){
            if(!vis[i]){
                if(detectCycleUtil(graph,vis,i,-1)){
                    return true;
                }

            }
        }
        return false;
    }
    public static boolean detectCycleUtil(ArrayList<edges>[]graph, boolean [] vis, int curr, int parent){
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            edges e  = graph[curr].get(i);
            //case 1-> if next is not visited and after visited next call give true means cycle exist
            if(!vis[e.edge]){
                if(detectCycleUtil(graph,vis,e.edge,curr)){
                    return true;
                }

            }
            //case 2 -> true if neighbour is visited but itis not parent then cycle exist
            else if(vis[e.edge]&&e.edge!=parent){
                return true;
            }
            //case 3
//            not cycle
        }
        return false;
    }
    public static void main(String[] args) {
        int v = 7;
        ArrayList<edges> [] arr= new ArrayList[v];
//      like  int ar[]  =new int[2];
        for(int i =0;i<v;i++){
            arr[i] = new ArrayList<>();
        }
        //for vertex 0;
        arr[0].add(new edges(0,1,5));
        arr[0].add(new edges(0,2,5));
        //for vertex 1;
        arr[1].add(new edges(1,0,5));
        arr[1].add(new edges(1,3,3));
        //for vrtex2
        arr[2].add(new edges(2,0,1));
        arr[2].add(new edges(2,4,2));
//        for vertex 3
        arr[3].add(new edges(3,1,3));
        arr[3].add(new edges(3,5,1));
        arr[3].add(new edges(3,4,1));
//        for vertex 4
        arr[4].add(new edges(4,2,2));
        arr[4].add(new edges(4,3,2));
        arr[4].add(new edges(4,5,2));


//        for vertex 5
        arr[5].add(new edges(5,3,2));
        arr[5].add(new edges(5,4,2));
        arr[5].add(new edges(5,6,2));

        //        for vertex 6
        arr[6].add(new edges(6,5,2));


//        let we want neighbour of 2

        for(int i=0;i<arr[2].size();i++){
            edges  e  = arr[2].get(i);
            System.out.println(e.edge);
        }

        System.out.println(detectCycle(arr));
    }
}

