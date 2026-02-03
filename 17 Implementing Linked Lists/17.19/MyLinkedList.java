import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 * My implementation of LinkedList with standard methods and an iterator.
 * @author Nicholas Webb
 * @version 2024-03-14
 */
public class MyLinkedList<T> {
    public final Node<T> NOT_FOUND = null;
    Node<T> beginMarker;
    Node<T> endMarker;
    private int modCount = 0;
    private int size;

    /**
     * This is the doubly linked list node.
     */
    private static class Node<T> {
        T data;
        Node<T> next;
        Node<T> prev;

        Node(T data, Node<T> p, Node<T> n) {
            this.data = data;
            this.next = n;
            this.prev = p;
        }
    }

    /**
     * Construct an empty LinkedList
     */
    public MyLinkedList() {
        clear();
    }

    /**
     * Returns the number of items in this collection.
     * @return the number of items in this collection.
     */
    public int size() {
        return this.size;
    }

    /**
     * Tests if some item is in this collection.
     * @param x any object
     * @return true if this collection contains an item equal to x.
     */
    public boolean contains(Object x) {
        return findPos(x) != NOT_FOUND;
    }

    /**
     * Adds an item to this collection, at the end.
     * @param data any object.
     * @return true.
     */
    public boolean add(T data) {
        addLast(data);
        return true;
    }

    /**
     * Adds an item to this collection, at the front.
     * Other items are slid one position higher.
     * @param data any object.
     */
    public void addFirst(T data) {
        add(0, data);
    }

    /**
     * Adds an item to this collection, at the end.
     * @param data Any object.
     */
    public void addLast(T data) {
        add(size(), data);
    }

    /**
     * Adds an item to this collection, at a specified position.
     * Items at or after that position are slid one position higher.
     * @param index position to add at.
     * @param data any object
     * @throws IndexOutOfBoundsException if index is not 
     *              between 0 and size(), inclusive.
     */
    public void add(int index, T data) {
        Node<T> p = getNode(index, 0, size());
        Node<T> newNode = new Node<T>(data, p.prev, p);
        newNode.prev.next = newNode;
        p.prev = newNode;
        size++;
        modCount++;
    }

    /**
     * Returns the first item in the list.
     * @return the first item in the list.
     * @throws NoSuchElementException if the list is empty.
     */
    public T getFirst() {
        if (isEmpty()) throw new NoSuchElementException();
        return getNode(0).data;
    }

    /**
     * Returns the last item in the list.
     * @return the last item in the list.
     * @throws NoSuchElementException if the list is empty.
     */
    public T getLast() {
        if (isEmpty()) throw new NoSuchElementException();
        return getNode(size() - 1).data;
    }

    /**
     * Removes an item from this collection
     * @param index the index of the object.
     * @return the item that was removed from the collection.
     */
    public T remove(int index) {
        return remove(getNode(index));
    }

    /**
     * Removes the first item in the list.
     * @return the item was removed from the collection.
     * @throws NoSuchElementException if the list is empty.
     */
    public T removeFirst() {
        if (isEmpty()) throw new NoSuchElementException();
        return remove(getNode(0));
    }

    /**
     * Removes the last item in the list.
     * @return the item was removed from the collection
     * @throws NoSuchElementException if the list is empty.
     */
    public T removeLast() {
        if (isEmpty()) throw new NoSuchElementException();
        return remove(getNode(size() - 1));
    }

    /**
     * Removes an item from this collection
     * @param x any object
     * @return true if this item was removed from the collection.
     */
    public boolean remove(Object x) {
        Node<T> pos = findPos(x);
        if (pos == NOT_FOUND) return false;
        else {
            remove(pos);
            return true;
        }
    }

    /**
     * Returns the item at position index.
     * @param index the index to search in.
     * @return the item at the position index.
     * @throws IndexOutOfBoundsException if index is out of range.
     */
    public T get(int index) {
        return getNode(index).data;
    }

    /**
     * Changes the item at position index.
     * @param index the index to change.
     * @param newVal the new value
     * @return the old value
     * @throws IndexOutOfBoundException if index is out of range.
     */
    public T set(int index, T newVal) {
        Node<T> p = getNode(index);
        T oldVal = p.data;
        p.data = newVal;
        return oldVal;
    }

    /**
     * Change the size of this collection to zero.
     */
    public void clear() {
        beginMarker = new Node<T>(null, null, null);
        endMarker = new Node<T>(null, beginMarker, null);
        beginMarker.next = endMarker;
        size = 0;
        modCount++;
    }

    /**
     * Returns true if collection is empty.
     * @return true if collection is empty.
     */
    public boolean isEmpty() {
        if (size() == 0) return true;
        return false;
    }

    /**
     * Obtains an Iterator object used to traverse the collection.
     * @return an iterator positioned prior to the first element.
     */
    public Iterator<T> iterator() {
        return new LinkedListIterator(0);
    }

    /**
     * Obtains a ListIterator object used to traverse the
     * collection bideirectionally.
     * @param index the index to start the iterator. Use size() to do 
     *          complete reverse traversal. Use 0 to do a complete forward traversal.
     * @return an iterator positioned prior to the requested element.
     * @throws IndexOutOfBoundsException if index is not between 0 and size(), inclusive.
     */
    public ListIterator<T> listIterator(int index) {
        return new LinkedListIterator(index);
    }

    /**
     * This is the implementation of the LinkedListIterator.
     * It maintains a notion of a current position and of course
     * the implicit referece to the Linked list
     */
    private class LinkedListIterator implements ListIterator<T> {
        private Node<T> current;
        private Node<T> lastVisited = null;
        private boolean lastMoveWasPrev = false;
        private int expectedModCount = modCount;
        private int index;

        /**
         * Create a LinkedListIterator
         * @param index for current position
         */
        public LinkedListIterator(int index) {
            current = getNode(index, 0, size());
            this.index = index;
        }

        /**
         * Retures true if hasNext.
         * @return true if hasNext.
         */
        public boolean hasNext() {
            if (expectedModCount != modCount) throw new ConcurrentModificationException();
            return current != endMarker;
        }

        /**
         * Returns next object in iterator
         * @return nextItem.
         */
        public T next() {
            if (!hasNext()) throw new NoSuchElementException();
            T nextItem = current.data;
            lastVisited = current;
            current = current.next;
            lastMoveWasPrev = false;
            index++;
            return nextItem;
        }

        /**
         * Remove item in iterator
         */
        public void remove() {
            if (expectedModCount != modCount) throw new ConcurrentModificationException();
            if (lastVisited == null) throw new IllegalStateException();
            MyLinkedList.this.remove(lastVisited);
            lastVisited = null;
            if (lastMoveWasPrev) current = current.next;
            expectedModCount++;
        }

        /**
         * Returns true if hasPrevious.
         * @return true if hasPrevious.
         */
        public boolean hasPrevious() {
            if (expectedModCount != modCount) throw new ConcurrentModificationException();
            return current != beginMarker.next;
        }

        /**
         * Returns object in collection at previous and moves iterator left.
         * @return previous object.
         */
        public T previous() {
            if (!hasPrevious()) throw new NoSuchElementException();
            current = current.prev;
            lastVisited = current;
            lastMoveWasPrev = true;
            index--;
            return current.data;
        }

        /** Not used */
        public void set(T data) {}
        public void add(T data) {}

        /**
         * Return previous Index.
         * @return previous index.
         */
        public int previousIndex() {
            return index - 1;
        }
        
        /**
         * Return next Index.
         * @return next index.
         */
        public int nextIndex() {
            return index + 1;
        }
    }

    /**
     * Returns the position of the first item matching x in this collection,
     * or NOT_FOUND if not found.
     * @param x any object.
     * @return the position of the first item matching x in this collection, or NOT_FOUND.
     */
    private Node<T> findPos(Object x) {
        for (Node<T> p = beginMarker.next; p != endMarker; p = p.next) {
            if (x == null) {
                if (p.data == null) return p;
            } else if (x.equals(p.data)) return p;
        }
        return NOT_FOUND;
    }

    /**
     * Removes the object contained in Node p.
     * @param p the Node containing the object.
     * @return the item that was removed from the collection.
     */
    private T remove(Node<T> p){
        p.next.prev = p.prev;
        p.prev.next = p.next;
        size--;
        modCount++;
        return p.data;
    }

    /**
     * Gets the Node at position index, which must range from lower to upper.
     * @param index index to search at.
     * @param lower lowest valid index.
     * @param upper highest valid index
     * @return internal node corresponding to index.
     * @throws IndexOutOfBoundsException if index is not between lower and upper, inclusive.
     */
    private Node<T> getNode (int index, int lower, int upper) {
        Node<T> p;
        if (index < lower || index > upper) throw new IndexOutOfBoundsException();
        if (index < size() / 2) {
            p = beginMarker.next;
            for (int i = 0; i < index; i++) {
                p = p.next;
            } 
        } else {
                p = endMarker;
                for (int i = size(); i > index; i--) {
                    p = p.prev;
                }
        }
        return p;
        
    }

    /**
     * Gets the Node position index, which must range from 0 to size() - 1.
     * @param index index to search at.
     * @return internal node corresponding to index.
     * @throws IndexOutOfBoundsException if index is not between 0 and size() - 1, inclusive.
     */
    private Node<T> getNode(int index) {
        return getNode(index, 0, size() - 1);
    }
}
