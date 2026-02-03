import java.util.LinkedList;
import java.util.List;

/**
 * Class for Vertex objects to store the name, their adjancency nodes, distance, and previous node as well as if it has been visited.
 * @author Nicholas Webb
 * @version 2024-03-15
 */
public class Vertex {
   public String teamName;
   public List<Edge> adj;
   public double dist;
   public Vertex prev;
   public boolean visited;

   /**
    * Constructor class to create and ensure all the data is reset.
    * @param teamName Name of the Team aka Node.
    */
   public Vertex(String teamName) {
    this.teamName = teamName;
    adj = new LinkedList<Edge>();
    reset();
   }

   /**
    * Method to reset distance, previous node, and visited.
    */
   public void reset() {
    dist = Graph.INFINITY;
    prev = null;
    visited = false;
   }
}
