/**
 * My version and interpretation of PriorityQueue using
 * the Comparable Interface. Has insert, remove, peek, size,
 * and isEmpty methods within.
 * @author Nicholas Webb
 * @version 2024-04-07
 */
public class MyPriorityQueue<T extends Comparable<T>> {
    Node<T> head;
    private int size;

    /**
     * Node inner class for queue to create linked list nodes
     */
    static class Node<T> {
        T data;
        Node<T> next;

        /**
         * Default node constructor
         * @param data Object to be input into the node
         */
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    /**
     * Constructor to create an empty priority queue.
     */
    public MyPriorityQueue() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Insert method to insert into priority queue based on objects
     * compareTo method.
     * @param data object to be inserted.
     */
    public void insert(T data) {
        if (head == null || data.compareTo(head.data) > 0) {
            Node<T> newNode = new Node<>(data);
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null && data.compareTo(current.next.data) <= 0) {
                current = current.next;
            }
            Node<T> newNode = new Node<>(data);
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    /**
     * Method to remove head of queue and returns the data to be worked.
     * @return head node of queue.
     */
    public T remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Priority queue is empty");
        }
        T removed = head.data;
        head = head.next;
        size--;
        return removed;
    }

    /** 
     * Method to peek and return the data from the head without removing
     * it from the PriorityQueue.
     * @return head node of queue.
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("No data to peek.");
        }
        return head.data;
    }

    /**
     * Method to return the size of the queue currently.
     * @return int size.
     */
    public int size() {
        return this.size;
    }

    /**
     * Method to check if queue is empty by checking if the head
     * is null
     * @return boolean
     */
    public boolean isEmpty() {
        return head == null;
    }
}