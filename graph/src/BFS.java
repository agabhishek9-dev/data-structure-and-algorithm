import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/*
 * BFS.java
 * ----------------
 * Graph diagram (ASCII):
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
 * Explanation:
 * - Vertex 0 connects to 1 and 2.
 * - Vertex 1 connects to 0 and 3.
 * - Vertex 2 connects to 0 and 4.
 * - Vertex 3 connects to 1,4,5.
 * - Vertex 4 connects to 2,3,5.
 * - Vertex 5 connects to 3,4,6.
 * - Vertex 6 connects to 5.
 *
 * Heading: Breadth-First Search (BFS) traversal on an undirected graph
 *
 * This file demonstrates a simple BFS traversal using an adjacency list
 * representation. It builds a small sample graph with 7 vertices and
 * performs a BFS starting from vertex 0, printing the visit order.
 *
 * Key ideas:
 * - Graph is represented as an array of adjacency lists: ArrayList<Edge>[]
 * - Each adjacency list stores `Edge` objects containing `src` and `dest`.
 * - BFS uses a `Queue<Integer>` to visit nodes level by level and a
 *   `boolean[] vis` to avoid revisiting nodes.
 *
 * Notes for revision:
 * - The current BFS marks a node as visited when it is removed from the
 *   queue. To avoid enqueueing the same neighbor multiple times, consider
 *   marking visited when enqueuing instead.
 */

public class BFS {
    /**
     * Inner class `Edge` represents an edge from `src` to `dest`.
     * We store both endpoints to make construction explicit in the sample graph.
     */
    static class Edge{
        int src;   // source vertex of the edge
        int dest;  // destination vertex of the edge

        Edge(int src, int dest){
            this.src = src;
            this.dest = dest;
        }
    }

    /**
     * createGraph
     * - Initializes the adjacency list array.
     * - Populates the graph with a fixed set of edges for demonstration.
     *
     * Parameters:
     * - graph: an array of ArrayList<Edge> with length V (vertices not passed
     *   explicitly here; caller must create the array with desired size).
     *
     * Implementation notes:
     * - For an undirected edge between u and v, we add Edge(u,v) to u's list
     *   and Edge(v,u) to v's list. In this sample we add both directions
     *   manually to show adjacency lists.
     */
    public static void createGraph(ArrayList<Edge> graph[]){

        // Allocate an empty adjacency list for each vertex
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<Edge>();
        }

        // Build sample graph edges (each undirected edge appears twice)
        // Edges from vertex 0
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
     * bfs
     * - Performs Breadth-First Search starting from vertex 0 and prints each
     *   vertex in the order it is visited.
     *
     * Parameters:
     * - graph: adjacency list representation of the graph
     * - V: number of vertices in the graph
     *
     * Algorithm/Logic:
     * 1. Create a queue to hold vertices to visit.
     * 2. Use a boolean `vis[]` to track visited vertices and prevent repeats.
     * 3. Enqueue the start vertex (0). In the loop, dequeue a vertex `curr`.
     *    If it has not been visited, print it and mark it visited. Then
     *    enqueue all of its neighbors.
     *
     * Implementation note:
     * - This implementation marks nodes as visited when they are removed
     *   from the queue. An alternative (often preferable) approach is to
     *   mark them visited when they are enqueued to prevent multiple
     *   enqueues of the same vertex.
     */
    public static void bfs (ArrayList<Edge> graph[], int V){

        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[V]; // all false by default

        // Start BFS from vertex 0
        q.add(0);

        // Continue until there are no more vertices in the queue
        while(!q.isEmpty()){
            int curr = q.remove(); // dequeue next vertex

            // If current vertex hasn't been visited, process it
            if(vis[curr] == false){
                System.out.print(curr + " "); // visit action: print vertex
                vis[curr] = true; // mark as visited

                // Enqueue all neighbors of `curr` (may enqueue duplicates)
                for(int i = 0; i < graph[curr].size(); i++){
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }

    /**
     * main
     * - Entry point: creates the graph and calls BFS.
     */
    public static void main(String[] args) {

        int V = 7; // number of vertices in the sample graph

        // Create adjacency list array and populate the sample graph
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);

        // Run BFS and print traversal order
        bfs(graph, V);
    }
}
