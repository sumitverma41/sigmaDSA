package sigmaDSA;

import java.util.*;

class Edge {
    int src;
    int dest;

    Edge(int s, int d) {
        src = s;
        dest = d;
    }
}

public class graphCycleDetectionDirected {

    static boolean dfs(ArrayList<Edge>[] graph, int curr, boolean[] visited, boolean[] stack) {

        visited[curr] = true;
        stack[curr] = true;

        for (Edge e : graph[curr]) {

            int nei = e.dest;

            if (!visited[nei]) {
                if (dfs(graph, nei, visited, stack))
                    return true;
            }

            else if (stack[nei]) {
                return true;
            }
        }

        stack[curr] = false;
        return false;
    }


    static boolean isCycle(ArrayList<Edge>[] graph, int V) {

        boolean[] visited = new boolean[V];
        boolean[] stack = new boolean[V];

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {
                if (dfs(graph, i, visited, stack))
                    return true;
            }
        }

        return false;
    }


    public static void main(String[] args) {

        int V = 5;

        ArrayList<Edge>[] graph = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));

        graph[2].add(new Edge(2, 1));

        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 2));

        System.out.println(isCycle(graph, V));
    }
}
