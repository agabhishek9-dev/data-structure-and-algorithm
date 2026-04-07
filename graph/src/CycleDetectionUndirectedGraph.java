import java.util.ArrayList;

/*
 * CycleDetectionUndirectedGraph.java
 * ----------------------------------
 * Heading: Detect cycle in an undirected graph using DFS
 *
 * What we are doing:
 * - Build a sample undirected graph using adjacency lists.
 * - Use depth-first search to explore vertices, passing along the parent
 *   of the current vertex so that the immediate back-edge to parent is
 *   ignored. If we encounter a visited neighbor that is not the parent,
 *   a cycle exists.
 *
 * Explanation:
 * - The graph is represented as an array of ArrayList<Edge>.
 *   Each undirected edge appears twice (u->v and v->u).
 * - `findCycle` visits nodes recursively and keeps track of the parent
 *   to avoid falsely treating the bidirectional nature of the graph as a cycle.
 *
 * ASCII sample graph:
 *
 *    0--1--2--3
 *    |  |
 *    4--5
 *
 * This graph contains a cycle (0-1-4-0 and other variations).
 */

public class CycleDetectionUndirectedGraph {
    /**
     * Edge stores source and destination vertices for clarity in adjacency lists.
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
     * - Initializes adjacency lists and inserts undirected edges.
     * - Every edge is added twice to simulate an undirected connection.
     */
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 4));
        graph[1].add(new Edge(1, 4));
        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));
        graph[2].add(new Edge(2, 1));
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 2));
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));
        graph[4].add(new Edge(4, 5));
        graph[5].add(new Edge(5, 4));
    }

    /**
     * findCycle
     * - Recursive DFS to detect cycle in undirected graph.
     *
     * Parameters:
     * - graph: adjacency list representation
     * - vis: visited array
     * - curr: current vertex
     * - parent: vertex from which we arrived at `curr`
     *
     * Logic:
     * 1. Mark `curr` visited.
     * 2. For each neighbor `e.dest`:
     *    - If already visited and not equal to `parent`, a cycle exists.
     *    - If not visited, recurse with `curr` as the new parent.
     * 3. Return false if no cycle found in subtree.
     */
    public static boolean findCycle(ArrayList<Edge> graph[], boolean vis[], int curr, int parent){
        vis[curr] = true;

        for(int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);

            if(vis[e.dest] == true && e.dest != parent){
                return true; // visited neighbor that isn't our parent -> cycle
            }
            else if (vis[e.dest] == false){
                if(findCycle(graph, vis, e.dest, curr)){
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        final int V = 6;
        ArrayList<Edge> graph[] = new ArrayList[V];

        createGraph(graph);
        boolean vis[] = new boolean[V];
        int curr = 0;
        int parent = -1; // root has no parent

        // If graph may have multiple components, loop over vertices similarly
        boolean res = findCycle(graph, vis, curr, parent);
        System.out.println(res);
    }
}
