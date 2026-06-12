package sigmaDSA;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class graphBipertiteOrNot {
    static class graph{
        int vertex;
        int edge;
        int weight;

    graph(int vertex,int edge,int weight){
        this.vertex=vertex;
        this.edge = edge;
        this.weight= weight;

    }


    public static boolean biperOrNot(ArrayList<graph>arr[]){
        boolean vis [] = new boolean[arr.length];
        int col[] =new int[arr.length];
        for(int j=0;j<col.length;j++){
            col[j]=-1;
        }
        for(int i=0;i<arr.length;i++){
            if(!vis[i]){
                col[i]=0;
               if(!biperOrNotUtil(arr,vis,i,col)) return false;
            }
        }
        return true;
    }
    public static boolean biperOrNotUtil(ArrayList<graph> arr[] ,boolean vis[],int start,int col[]){
        Queue<Integer>q = new LinkedList<>();
        q.add(start);

        while(!q.isEmpty()){
           int curr = q.remove();
            if(!vis[curr]){

                vis[curr]=true;
            }
           for(int i=0;i<arr[curr].size();i++){
               graph g = arr[curr].get(i);

               if(col[g.edge]==-1){
                   if(col[curr]==1){
                       col[g.edge]=0;
                   }
                   else{
                       col[g.edge]=1;
                   }
               }
//               System.out.println("hlo");
//               System.out.println(col[g.edge]);
//               System.out.println(col[curr]); use for debugging

               if(col[g.edge]==col[curr]){
                   return false;

               }

             if(!vis[g.edge])  {
                 q.add(g.edge);
             }
           }

        }
    return true;
    }
    }

    public static void main(String[] args) {
        int v = 4;
        ArrayList<graph> [] arr= new ArrayList[v];
//      like  int ar[]  =new int[2];
        for(int i =0;i<v;i++){
            arr[i] = new ArrayList<>();
        }
        //for vertex 0;
        arr[0].add(new graph(0,1,5));
        arr[0].add(new graph(0,2,5));

        //for vertex 1;
        arr[1].add(new graph(1,0,5));
        arr[1].add(new graph(1,2,1));
        arr[1].add(new graph(1,3,1));
        //for vrtex2
        arr[2].add(new graph(2,0,1));
        arr[2].add(new graph(2,3,1));

//        for vertex 3
        arr[3].add(new graph(3,1,3));
        arr[3].add(new graph(3,2,1));
//        for vertex 4
//        arr[4].add(new graph(4,2,2));

        boolean b[]=new boolean[v];
        System.out.println(graph.biperOrNot(arr));

    }

}
