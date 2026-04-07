import java.util.ArrayList;

/*
 * AllPathsFromSourceToTarget.java (modified DFS)
 * -----------------------------------------
 * Heading: Enumerate all simple paths from a source to a target in a graph
 *
 * What we are doing:
 * - Constructing a small sample graph using adjacency lists.
 * - Recursively exploring all simple paths from a given `source` to
 *   a `target`, printing each path as it is found.
 *
 * Explanation and key ideas:
 * - Graph is represented as an array of adjacency lists: ArrayList<Edge>[]
 * - `Edge` stores `src` and `dest` to make construction explicit.
 * - `getPaths` performs DFS-like recursion, using a `vis[]` array to avoid
 *   revisiting vertices and thereby preventing cycles in reported paths.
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
 *
 * Notes for revision:
 * - The current `getPaths` implementation marks `vis[curr]=true` before
 *   recursing and resets it after returning. A more typical pattern is to
 *   mark the neighbor as visited (e.g., `vis[e.dest] = true`) before the
 *   recursive call to prevent parallel paths from interfering. Review the
 *   visit-marking logic if you see duplicate or missing paths.
 */

public class AllPathsFromSourceToTarget {
    /**
     * Edge represents an adjacency list entry from `src` to `dest`.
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
     * - Initializes adjacency lists and populates the sample graph.
     *
     * Parameters:
     * - graph: array of ArrayList<Edge> to fill with adjacency entries.
     */
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        // Build sample undirected graph (each undirected edge is represented
        // twice: u->v and v->u) used for demonstration and testing.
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
     * getPaths
     * - Recursively finds and prints all simple paths from `curr` to `target`.
     *
     * Parameters:
     * - graph: adjacency list representation of the graph
     * - vis: shared boolean[] tracking visited vertices for the current path
     * - curr: current vertex being explored
     * - path: accumulated path string (e.g., "0 1 3")
     * - target: destination vertex
     *
     * Logic:
     * - If `curr` equals `target`, print the accumulated `path` and return.
     * - Otherwise, iterate neighbors; for each unvisited neighbor, mark
     *   (visit), recurse to extend the path, then unmark (backtrack).
     *
     * Revision note:
     * - The current code marks `vis[curr]=true` inside the loop before
     *   recursing and resets it after backtracking. This works but is
     *   unconventional — commonly you mark the neighbor as visited before
     *   recursing (e.g., `vis[e.dest] = true`) to prevent simultaneous
     *   exploration from interfering. If you get unexpected paths, try
     *   changing the visit-marking position.
     */
    public static void getPaths(ArrayList<Edge> graph[], boolean vis[], int curr, String path, int target){
        if(curr == target){
            System.out.println(path);
            return;
        }

        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);

            if(vis[e.dest] == false){
                // mark current as visited while exploring this branch
                vis[curr] = true;
                getPaths(graph, vis, e.dest, path + e.dest, target);
                // unmark to allow other branches to use `curr` in different paths
                vis[curr] = false;
            }
        }
    }

    /**
     * main
     * - Builds the sample graph and prints all paths from `source` to `target`.
     */
    public static void main(String[] args) {
        int V = 7;
        ArrayList<Edge> graph[] = new ArrayList[V];

        createGraph(graph);
        int source = 0;
        int target = 5;
        // start path string with the source vertex
        getPaths(graph, new boolean[V], source, "0", target);
    }

}

// Reference : Apna College : https://www.youtube.com/watch?v=59fUtYYz7ZU&t=5341s
