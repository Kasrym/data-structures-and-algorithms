import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * This class compares the distribution of hash values obtained from a custom hash function
 * with the distribution of hash values obtained from generating random numbers.
 * @author Nicholas Webb
 * @version 2024-04-30
 */
public class Exercise20_17 {
    /**
     * Main method to perform the hash comparison.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        String[] words = readDictionary("dictionary.txt");
        if (words == null) {
            System.err.println("Error loading dictionary.");
            return;
        }

        int tableSize = 2 * words.length;
        MyHashMap myHashMap = new MyHashMap(tableSize);

        // Apply hash function to each word and count the number of times each position is hashed to
        for (String word : words) {
            int hash = customHashFunction(word);
            int index = hash % tableSize;
            if (index < 0) index += tableSize;
            myHashMap.put(String.valueOf(index), myHashMap.get(String.valueOf(index)) + 1);
        }

        // Compare distribution with theoretical random numbers
        int[] randomDistribution = new int[tableSize];
        Random random = new Random();
        for (int i = 0; i < 10000; i++) {
            int randomIndex = random.nextInt(tableSize);
            randomDistribution[randomIndex]++;
        }

        // Output results
        System.out.println("Distribution from hash function:");
        myHashMap.printDistribution();
        System.out.println("\nDistribution from random numbers:");
        printDistribution(randomDistribution);
    }

    /**
     * Function to read the dictionary file and return it as a String Array.
     * @param filename Name of file.
     * @return String[] word list
     */
    private static String[] readDictionary(String filename) {
        List<String> wordList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(new File(filename)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                wordList.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return wordList.toArray(new String[0]);
    }

    /**
     * Custom hash function.
     * @param word The word to be hashed.
     * @return The hash value.
     */
    private static int customHashFunction(String word) {
        // Example hash function: sum of ASCII values of characters
        int hash = 0;
        for (char c : word.toCharArray()) {
            hash = hash * 31 + (int)c;
        }
        return hash;
    }

    /**
     * Utility method to print distribution.
     * @param distribution The distribution array to be printed.
     */
    private static void printDistribution(int[] distribution) {
        for (int i = 0; i < distribution.length; i++) {
            System.out.println(i + ": " + distribution[i]);
        }
    }
}

/**
 * Custom hash map implementation.
 */
class MyHashMap {
    private int size;
    private Entry[] table;

    /**
     * Constructor to create a hash map with a specified size.
     * @param size The size of the hash map.
     */
    public MyHashMap(int size) {
        this.size = size;
        table = new Entry[size];
    }

    /**
     * Put method to add a key-value pair to the hash map.
     * @param key   The key.
     * @param value The value.
     */
    public void put(String key, int value) {
        int index = Integer.parseInt(key);
        Entry entry = new Entry(key, value);

        if (table[index] == null) {
            table[index] = entry;
        } else {
            Entry current = table[index];
            while (current.next != null) {
                current = current.next;
            }
            current.next = entry;
        }
    }

    /**
     * Get method to retrieve the value based on the key.
     * @param key The key.
     * @return The value associated with the key, or -1 if not found.
     */
    public int get(String key) {
        int index = Integer.parseInt(key);
        Entry current = table[index];
        int value = 0;
        while (current != null) {
            value += current.value;
            current = current.next;
        }
        return value;
    }

    /**
     * Inner class to represent each entry in the hash map.
     */
    private static class Entry {
        @SuppressWarnings("unused")
        String key;
        int value;
        Entry next;

        /**
         * Constructor to create an entry with a key-value pair.
         * @param key   The key.
         * @param value The value.
         */
        Entry(String key, int value) {
            this.key = key;
            this.value = value;
            next = null;
        }
    }

    /**
     * Utility method to print distribution.
     */
    public void printDistribution() {
        for (int i = 0; i < size; i++) {
            System.out.println(i + ": " + get(String.valueOf(i)));
        }
    }
}
