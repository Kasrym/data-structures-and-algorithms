/**
 * Class to hold the edge to point to destination with cost(1).
 * @author Nicholas Webb
 * @version 2024-03-15
 */
public class Edge {
    public Vertex     dest;   // Second vertex in Edge
    public double     cost;   // Edge cost
    
    /**
     * Constructor for an Edge object.
     * @param d Vertex
     * @param c Cost(default is 1)
     */
    public Edge( Vertex d, double c ) {
        dest = d;
        cost = c;
    }
}