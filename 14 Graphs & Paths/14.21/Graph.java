import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;

/**
 * Graph class that holds the vertex math, and has function to process the graph such as
 * adding an Edge, to route all the paths using BFS Algorithm using unweighted
 * but directed paths.
 * @author Nicholas Webb
 * @version 2024-03-16
 */
public class Graph {
    public static final double INFINITY = Double.MAX_VALUE;
    public Map<String,Vertex> vertexMap = new HashMap<String,Vertex>();

    /**
     * Method to create an Edge object and checks if Vertex exists then adds it to Vertex v's adjancy
     * @param sourceName Source Node.
     * @param destName Destination Node.
     * @param cost Cost of path.
     */
    public void addEdge(String sourceName, String destName, double cost) {
        Vertex v = getVertex(sourceName);
        Vertex w = getVertex(destName);
        v.adj.add(new Edge(w, cost));
    }

    /**
     * Method to print the Shortest Path by calling the unweighted function, then calls printPath.
     * @param startName Source Node
     * @param destName Destination Node
     */
    public void printShortestPath(String startName, String destName) {
        unweighted(startName);

        Vertex dest = vertexMap.get(destName);
        if (dest == null) {
            throw new NoSuchElementException("Destination vertex not found");
        }
        if (dest.dist == INFINITY) {
            System.out.println(String.format("No proof that %s is better than %s.", startName, destName));
            return;
        }
        
        System.out.print(String.format("Proof that %s is better than %s: ", startName, destName));
        printPath(dest);
        System.out.println();
        
    }

    /**
     * Method to print the Path from Source to Destination recursively to go from dest to source.
     * @param dest Destination node.
     */
    private void printPath(Vertex dest) {
        if (dest.prev != null) {
            printPath(dest.prev);
            System.out.print(" -> " );
        }
        System.out.print(dest.teamName); 
    }

    /**
     * Method to get a Vertex and if it doesn't exist creates a vertex.
     * @param vertexName
     * @return Vertex
     */
    private Vertex getVertex(String vertexName) {
        Vertex v = vertexMap.get(vertexName);
        if (v == null) {
            v = new Vertex(vertexName);
            vertexMap.put(vertexName, v);
        }
        return v;
    }
    
    /**
     * Method to reset all values within vertex to clear destination nodes and distance.
     */
    private void clearAll() {
        for (Vertex v : vertexMap.values()) { 
            v.reset();;
        }
    }

    /**
     * Method to use BFS to traverse through each node using a queue setting distance and previous node.
     * @param startName Source Name.
     */
    public void unweighted(String startName) {
        clearAll();;

        Vertex start = vertexMap.get(startName);
        if (start == null) throw new NoSuchElementException("Start vertex not found");

        Queue<Vertex> q = new LinkedList<Vertex>();
        q.add(start);
        start.dist = 0;

        while (!q.isEmpty()) {
            Vertex v = q.remove();

            for (Edge e : v.adj) {
                Vertex w = e.dest;
                if (w.dist == INFINITY) {
                    w.dist = v.dist + 1;
                    w.prev = v;
                    q.add(w);
                }
            }
        }
    }
}
