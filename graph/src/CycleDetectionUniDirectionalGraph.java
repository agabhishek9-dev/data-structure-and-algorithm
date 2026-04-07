import java.util.ArrayList;

/*
 * CycleDetectionUniDirectionalGraph.java
 * -------------------------------------
 * Heading: Cycle detection in a directed graph using DFS + recursion stack
 *
 * What we are doing:
 * - Build a small directed graph via adjacency lists.
 * - Use a depth-first search with a recursion-stack (`recStack[]`) to
 *   detect back-edges which indicate cycles in directed graphs.
 *
 * Key idea:
 * - `vis[]` marks nodes that have been visited at all.
 * - `recStack[]` marks nodes currently on the active recursion path.
 *   If we encounter an edge to a node with `recStack[node] == true`,
 *   that edge is a back-edge and a cycle exists.
 *
 * ASCII graph used in createGraph (directed edges shown):
 *
 *   0 -> 2 -> 3 -> 0   (cycle among 0,2,3)
 *   1 -> 0             (edge from 1 to 0)
 *
 * Notes:
 * - `checkForCycle` should not return false early inside the neighbor
 *   loop; it should continue checking all neighbors unless a cycle is
 *   found and `true` is returned to propagate upward.
 * - To detect cycles in any component, `main` should call the checker
 *   for every vertex that has not yet been visited.
 */

public class CycleDetectionUniDirectionalGraph {
    /**
     * Simple Edge class: stores source and destination vertices for clarity.
     */
    public static class Edge {
        int src;
        int dest;

        Edge(int src, int dest){
            this.src = src;
            this.dest = dest;
        }
    }

    /**
     * createGraph
     * - Initializes adjacency lists and adds directed edges for the sample.
     * - The sample creates a directed cycle 0 -> 2 -> 3 -> 0.
     */
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,2));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,0));
        graph[1].add(new Edge(1,0));
    }

    /**
     * checkForCycle
     * - DFS-based cycle detection for directed graphs.
     *
     * Parameters:
     * - graph: adjacency list representation
     * - vis: tracks globally visited vertices
     * - curr: current vertex being explored
     * - recStack: tracks vertices on the current recursion path
     *
     * Logic:
     * 1. Mark `curr` as visited and push it to `recStack`.
     * 2. For each neighbor `e.dest`:
     *    - If `recStack[e.dest]` is true, we've found a back-edge => return true.
     *    - Else if neighbor not visited, recurse; if recursion finds a cycle,
     *      propagate `true` upwards.
     *    - Otherwise (neighbor visited and not in recStack), skip it and
     *      continue checking other neighbors.
     * 3. After exploring all neighbors, pop `curr` from `recStack` and return false.
     */
    static boolean checkForCycle(ArrayList<Edge> graph[], boolean vis[], int curr, boolean recStack[]){
        vis[curr] = true;
        recStack[curr] = true;

        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);

            // If neighbor is on the recursion stack, a cycle exists
            if(recStack[e.dest] == true){
                return true;
            }
            // If neighbor not visited, recurse into it
            else if(vis[e.dest] == false) {
                if(checkForCycle(graph, vis, e.dest, recStack)){
                    return true; // propagate found cycle
                }
            }
            // else: neighbor already visited and not in recStack -> ignore
        }

        // Remove current node from recursion stack before returning
        recStack[curr] = false;
        return false;
    }

    /**
     * main
     * - Constructs graph and checks for cycles. To check all components,
     *   loop over vertices and call `checkForCycle` for unvisited nodes.
     */
    public static void main(String[] args) {
        final int V = 7;
        ArrayList<Edge> graph[] = new ArrayList[V];
        boolean vis[] = new boolean[V];
        boolean recStack[] = new boolean[V];

        createGraph(graph);

        // To detect cycles anywhere in the graph, iterate all vertices.
        boolean found = false;
        for (int i = 0; i < V; i++){
            if(!vis[i]){
                if(checkForCycle(graph, vis, i, recStack)){
                    found = true;                    
                    System.out.println(found);
                    break;
                }
            }
        }
    }
}

// Source : Apna College : https://www.youtube.com/watch?v=59fUtYYz7ZU&t=5341s - important, check for dry run
    
