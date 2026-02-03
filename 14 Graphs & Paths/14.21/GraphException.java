/**
 * GraphException Class to provide custom error messages in Graph.java taken from textbook.
 * @author Nicholas Webb
 * @version 2024-03-15
 */
public class GraphException extends RuntimeException {
    public GraphException(String name) {
        super(name);
    }
}
