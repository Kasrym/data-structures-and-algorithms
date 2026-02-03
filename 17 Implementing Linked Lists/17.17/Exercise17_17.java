import java.util.Iterator;
import java.util.Scanner;

/**
 * Heuristic model to move accessed item to front of Linked List. I implement by removing it from 
 * the list and then adding to front.
 * @author Nicholas Webb
 * @version 2024-03-15
 */
public class Exercise17_17 {
    /**
     * Main method to run move to front program.
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("Welcome to an interactive program that demonstrates moving an object in a linked list to the front.");
        Scanner input = new Scanner(System.in);
        System.out.print("Would you like to see this run? (y/n): ");
        if (input.next().toLowerCase().equals("n")) {
            input.close();
            return;
        }
        input.close();
        System.out.println("First we will create a list of 5 integers which will be ");
        MyLinkedList<Integer> integerList = new MyLinkedList<>();
        integerList.add(1);
        integerList.add(2);
        integerList.add(3);
        integerList.add(4);
        integerList.add(5);
        print(integerList);
        for (int i = 0; i < integerList.size(); i++) {
            access(integerList);
            print(integerList);
        }
        System.out.println();

        System.out.println("Now we will do 5 strings");
        MyLinkedList<String> stringList = new MyLinkedList<>();
        stringList.add("Hello");
        stringList.add("From");
        stringList.add("Mr.");
        stringList.add("Nick");
        stringList.add("Webb");
        print(stringList);
        for (int i = 0; i < stringList.size(); i++) {
            access(stringList);
            print(stringList);
        }System.out.println();

        System.out.println("Now we will do 5 doubles");
        MyLinkedList<Double> doubleList = new MyLinkedList<>();
        doubleList.add(3.14);
        doubleList.add(2.718);
        doubleList.add(1.618);
        doubleList.add(4.669);
        doubleList.add(0.577);
        print(doubleList);
        for (int i = 0; i < doubleList.size(); i++) {
            access(doubleList);
            print(doubleList);
        }
    }

    /**
     * Method to print linked list using an iterator.
     * @param <T> Showing that it is a Generic method
     * @param list Generic MyLinkedList.
     */
    public static <T> void print(MyLinkedList<T> list) {
        System.out.print("Current state of LinkedList [");
        Iterator<T> itr = list.iterator();
        while (itr.hasNext()) {
            System.out.print(itr.next() + " ");
        }
        System.out.println("]");
    }

    /**
     * Method to access the last item and bubble it to the front
     * @param <T> Showing that it is a Generic method
     * @param list Generic MyLinkedList
     */
    public static <T> void access(MyLinkedList<T> list) {
        T data = list.get(list.size() - 1);
        System.out.println("We will access the last item: " + data);
        list.removeLast();
        list.addFirst(data);
    }
}