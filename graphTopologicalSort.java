package sigmaDSA;
import java.util.*;
 class Grph{
    int ver;
    int edge;
    Grph(int ver,int edge){
        this.ver = ver;
        this.edge = edge;
    }

}



public class graphTopologicalSort {
   static Stack<Integer>st = new Stack<>();
    public static void dfs(ArrayList<Grph>[]g){
        boolean vis[]=new boolean[g.length];
        for(int i =0;i<vis.length;i++){
            if(!vis[i]){
                dfsUtil(g,vis,i);
            }
        }
    }

    public static void dfsUtil(ArrayList<Grph>[]g,boolean vis[],int curr){
        vis[curr]=true;

        for(int i=0;i<g[curr].size();i++){
            Grph gr = g[curr].get(i);
            if(!vis[gr.edge]){
                dfsUtil(g,vis,gr.edge);

            }
        }
            st.push(curr);
    }

    public static void main(String[] args) {




        int V = 6;
        ArrayList<Grph>[]g = new ArrayList[V];
        for(int i=0;i<V;i++)g[i]=new ArrayList<>();


        g[2].add(new Grph(2,3) );

        g[3].add(new Grph(3,1) );

        g[4].add(new Grph(4,0) );
        g[4].add(new Grph(4,1) );

        g[5].add(new Grph(5,0) );
        g[5].add(new Grph(5,2) );

        dfs(g);
        while(!st.isEmpty()){

        System.out.println(st.pop());
        }

    }



}

