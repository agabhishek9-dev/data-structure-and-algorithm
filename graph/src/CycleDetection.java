import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CycleDetection {   // use of modified DFS with 2 visited arrays

    static class Edge{
        int src;    // source vertex of this edge
        int dest;   // destination vertex of this edge

        public Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){
        // Initialize each index of adj list array with empty ArrayList
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<Edge>();
        }

        // Manually add bidirectional edges to create undirected graph
        graph[0].add(new Edge(0,2));
        graph[1].add(new Edge(1,0));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,0));

    }

    // ⭐ KEY RECURSIVE FUNCTION - Detects cycles using TWO visited arrays
    public static boolean isCycleDetected(ArrayList<Edge> graph[], boolean vis[], int curr, boolean rec[]){

        vis[curr]=true;           // Mark node as visited (permanent)
        rec[curr]=true;           // Mark node as in current RECURSION STACK

        // Check all neighbors of current node
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);

            // ⭐ MOST IMPORTANT LINE: CYCLE DETECTED!
            if(rec[e.dest]==true){      // Back edge to node in current recursion stack
                return true;            // Found cycle!
            }
            // ⭐ SECOND IMPORTANT CHECK: Unvisited node - explore further
            else if (!vis[e.dest]) {
                if(isCycleDetected(graph, vis, e.dest, rec)) {
                    return true;        // Cycle found in subtree
                }
            }
            // Note: if(vis[e.dest] && !rec[e.dest]) - already processed, safe to skip
        }

        // ⭐ BACKTRACK: Remove from recursion stack (no cycle in this path)
        rec[curr]=false;
        return false;
    }

    public static void main(String[] args) {
        int V = 7;                             // Total vertices (0 to 6)
        ArrayList<Edge> graph[] = new ArrayList[V];  // Adjacency list representation
        createGraph(graph);                    // Build the graph

        // Initialize visited arrays - false means unvisited
        boolean vis[] = new boolean[V];        // Global visited tracking
        boolean rec[] = new boolean[V];        // Current recursion stack tracking

        for(int i=0;i<vis.length;i++){
            vis[i]=false;
        }

        int curr=0;

        for(int i=0;i<V;i++){
            if(vis[i]==false){
                // START node from DFS
                boolean res = isCycleDetected(graph, vis, curr, rec);
                if(res){
                    System.out.println("Cycle exists: " + res);  // true (cycles exist like 3-4-5)
                    break;  // come out of the loop without checking all nodes on getting first True i.e res==true
                }
                else {
                    System.out.println("Cycle exists: " + res);  // true (cycles exist like 3-4-5)
                    break;  // come out of the loop without checking all nodes on getting first True i.e res==true
                }
            }
        }
    }
}


//Resource : Apna colege : https://www.youtube.com/watch?v=59fUtYYz7ZU&t=5341s