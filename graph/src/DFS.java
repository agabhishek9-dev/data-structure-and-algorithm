import java.util.ArrayList;

/*
 * ----------------
 * Heading: Depth-First Search (DFS) traversal on an undirected graph
 *
 * What we are doing:
 * - Build a small sample graph using an adjacency list representation.
 * - Perform a DFS traversal starting from a given vertex and print the
 *   visit order.
 *
 * Explanation:
 * - The graph is represented as an array of ArrayList<Edge>, where each
 *   list contains edges originating from that vertex.
 * - `Edge` stores `src` and `dest` for clarity when constructing the
 *   sample graph.
 * - DFS is implemented recursively with a `boolean[] vis` to avoid revisits.
 *
 * ASCII graph diagram:
 *
 *   (0)
 *   / \
 * (1) (2)
 *  |    |
 * (3)--(4)
 *  \\  /
 *   (5)
 *   |
 *  (6)
 */

public class DFS {
    /**
     * Inner class `Edge` represents a directed adjacency entry from `src`
     * to `dest`. We store both endpoints to make the sample graph explicit.
     */
    static class Edge{
        int src;   // source vertex
        int dest;  // destination vertex

        Edge(int src, int dest){
            this.src = src;
            this.dest = dest;
        }
    }

    /**
     * createGraph
     * - Initializes adjacency lists and populates them with sample edges.
     *
     * Parameters:
     * - graph: an array of ArrayList<Edge> that will hold adjacency lists.
     * - V: number of vertices (provided for clarity; graph.length should be V).
     *
     * Notes:
     * - For an undirected edge between u and v, add entries for both u->v
     *   and v->u. This method fills both directions manually for the sample.
     */
    public static void createGraph(ArrayList<Edge> graph[], int V){
        // allocate lists for every vertex
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        // Build the sample graph edges (undirected edges represented twice)
        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,2));

        // Edges from vertex 1
        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,3));

        // Edges from vertex 2
        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,4));

        // Edges from vertex 3
        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,4));
        graph[3].add(new Edge(3,5));

        // Edges from vertex 4
        graph[4].add(new Edge(4,2));
        graph[4].add(new Edge(4,3));
        graph[4].add(new Edge(4,5));

        // Edges from vertex 5
        graph[5].add(new Edge(5,3));
        graph[5].add(new Edge(5,4));
        graph[5].add(new Edge(5,6));
    }

    /**
     * dfs
     * - Recursive Depth-First Search.
     *
     * Parameters:
     * - graph: adjacency list representation
     * - curr: current vertex being visited
     * - vis: visited marker array shared across the traversal
     *
     * Logic details:
     * 1. Print or process the current vertex and mark it visited.
     * 2. Iterate over neighbors; for each neighbor not yet visited,
     *    recursively call `dfs`.
     *
     * Implementation note:
     * - This is a standard recursive DFS. For very deep graphs, recursion
     *   depth may be a concern; an iterative stack-based DFS can be used
     *   alternatively.
     */
    public static void dfs(ArrayList<Edge> graph[], int curr, boolean vis[]){
        // Visit action: print current vertex (newline included)
        System.out.println(curr + " ");
        // mark current as visited to avoid cycles
        vis[curr] = true;

        // recurse for all neighbors of `curr` that are unvisited
        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(vis[e.dest] == false){
                dfs(graph, e.dest, vis);
            }
        }
    }

    /**
     * main
     * - Entry point: constructs sample graph and runs DFS from a start vertex.
     *
     * Notes for revision:
     * - To traverse all connected components, iterate over all vertices and
     *   call `dfs` for each vertex that is not yet visited (use shared `vis[]`).
     */
    public static void main(String[] args) {
        int V = 7; // number of vertices in the sample graph
        ArrayList<Edge> graph[] = new ArrayList[V];

        boolean vis[] = new boolean[V]; // visited flags, initially false
        createGraph(graph, V);

        // Start DFS from vertex 1 (change to 0 or loop over all vertices as needed)
        dfs(graph, 1, vis);
    }
}
