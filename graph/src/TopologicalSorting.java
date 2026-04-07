import java.util.ArrayList;
import java.util.Stack;

/*
 * TopologicalSorting.java
 * -----------------------
 * Heading: Compute topological order of a directed acyclic graph (DAG)
 *
 * What we are doing:
 * - Build a sample DAG via adjacency lists.
 * - Perform DFS-based topological sorting by recursively visiting
 *   each vertex and pushing it onto a stack after all its descendants
 *   have been processed.
 * - Finally, pop the stack to obtain the topological order.
 *
 * Explanation:
 * - The graph is represented as an array of ArrayList<Edge>.
 * - `Edge` stores source and destination so the adjacency list is explicit.
 * - `getTopologocalSort` is a standard post-order DFS that pushes vertices
 *   onto a stack only after exploring all outgoing edges.
 * - `main` iterates all vertices to ensure disconnected components are covered.
 *
 * ASCII graph used in createGraph (edges point rightwards):
 *
 *    5 -> 0
 *    |
 *    v
 *    2 -> 3 -> 1
 *
 *    4 -> 0
 *    |
 *    v
 *    1
 */

public class TopologicalSorting {
    /**
     * Simple representation of a directed edge from `src` to `dest`.
     */
    public static class Edge{
        int src;
        int dest;

        Edge(int src, int dest){
            this.src = src;
            this.dest = dest;
        }
    }

    /**
     * createGraph
     * - Allocates adjacency lists and populates the sample DAG.
     *
     * The method builds the following directed edges:
     * 5->0, 5->2, 4->0, 4->1, 2->3, 3->1.
     *
     * The graph has two "sources" (vertices with no incoming edges): 4 and 5.
     */
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        graph[5].add(new Edge(5,0));
        graph[5].add(new Edge(5,2));
        graph[4].add(new Edge(4,0));
        graph[4].add(new Edge(4,1));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,1));
    }

    /**
     * getTopologocalSort
     * - Recursive helper for topological sorting.
     *
     * Parameters:
     * - graph: adjacency list representation
     * - vis: visited array shared across calls
     * - curr: current vertex being processed
     * - stk: stack used to collect vertices in post-order
     *
     * Logic:
     * 1. Mark current vertex visited.
     * 2. Recurse on all unvisited neighbors.
     * 3. After visiting descendants, push `curr` onto the stack.
     *
     * This ensures that a vertex appears on the stack only after all
     * vertices it points to have been placed below it, yielding a valid
     * topological ordering when the stack is later popped.
     */
    public static void getTopologocalSort(ArrayList<Edge> graph[], boolean vis[], int curr, Stack<Integer> stk){
        vis[curr] = true;

        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(vis[e.dest] == false){
                getTopologocalSort(graph, vis, e.dest, stk);
            }
        }
        stk.push(curr);
    }

    public static void main(String[] args) {
        final int V = 6;
        ArrayList<Edge> graph[] = new ArrayList[V];
        boolean vis[] = new boolean[V];
        Stack<Integer> stk = new Stack<>();

        createGraph(graph);
        
        // walk through every vertex (handles disconnected components)
        for(int i = 0; i < V; i++){
            if(vis[i] == false){
                getTopologocalSort(graph, vis, i, stk);
            }
        }
        
        // pop the stack to output the topological order
        while (!stk.isEmpty()) {
            System.out.println(stk.pop() + " ");
        }      
      
    }
}
