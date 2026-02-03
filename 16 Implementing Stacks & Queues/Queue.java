import java.util.NoSuchElementException;

/**
 * My implementation of a Queue. Head is first element, tail is the last element.
 * Data moves out from the head, and is inserted to the tail.
 * @author Nicholas Webb
 * @version 2024-03-01
 */
public class Queue<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    /**
     * Creates inner class for Node of Anytype to track the 
     * data that is input, as well as where the next node is located.
     */
    private static class Node<T> {
        private T data;
        private Node<T> next;

        /**
         * Constructor for creating a Node
         * @param data Data to be input into node.
         */
        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    /**
     * Queue Constructor to create first empty Node as null, with 
     * size of 0.
     */
    public Queue() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Checks if Queue is empty or not.
     * @return boolean
     */
    public boolean isEmpty() {
        return head == null;
    }

    /**
     * Checks the current size of the Queue.
     * @return
     */
    public int size() {
        return size;
    }
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return head.data;
    }

    /**
     * Method to enqueue a new item onto the Queue by creating a new Node for the item
     * linking it to the top node, and moving head to this node and increases Queue size.
     * @param item Object to be placed onto the Queue.
     */
    public void enqueue(T item) {
        Node<T> newNode = new Node<>(item);
        if (isEmpty()) {
            head = newNode;
            tail = newNode; // If queue is empty, both head and tail point to the new node
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * Method to dequeue an object off the Queue. It first checks if the Queue is empty, if it is
     * it will through an Error of NoSuchElementException. Pulls Object from top node
     * updates top to next, and decreases size. Unreferenced node subject to garbage collection.
     * @return Object from Queue
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        T data = head.data;
        head = head.next;
        if (head == null) {
            tail = null; // If queue becomes empty after dequeue, update tail to null
        }
        size--;
        return data;
    }
}
