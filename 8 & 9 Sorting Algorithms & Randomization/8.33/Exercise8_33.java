import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Reads in dictionary.txt file, sorts the string and checks and displays anagram pairs.
 * @author Nicholas Webb
 * @version 2024-02-22
 */
public class Exercise8_33{
    /**
     * Method to parse dictionary file into a HashMap with key being dictionary term, and value
     * being char sorted array. This method will call sort method, input into the hasmap and check
     * if value is already in hashmap.
     * @param filename Name of dictionary file.
     */
    public static void parseDictionary(String filename) {
        Scanner fileIn = null;
        try{
            fileIn = new Scanner(new FileReader(filename));
            Map<String, String> dictionarycharsort = new HashMap<>();

            // Read value from dictionary file
            while(fileIn.hasNextLine()) {
                String key = fileIn.nextLine().trim();
                String value = charSort(key);
                dictionarycharsort.put(key, value);
                // Checks for matching value. Returns key if found, null if not.
                String anagramKey = getKeyByValue(value, dictionarycharsort);
                if (anagramKey != null && !anagramKey.matches(key)) {
                    System.out.printf("%s and %s are anagrams.\n", key, anagramKey);
                }
            }
        } catch (IOException e) {
            System.err.print("An IO Exception occurred.");
        } finally {
            if (fileIn != null) fileIn.close();
        }
    }

    /**
     * Method to sort dictionary key string in alphabetical order.
     * @param key String to be sorted.
     * @return sorted String.
     */
    public static String charSort(String key) {
        char[] letters = key.toCharArray();
        Arrays.sort(letters);
        return new String(letters);        
    }

    /**
     * Method to return key if there is a matching value(anagram)
     * @param value Sorted value to be searched.
     * @param dictionarycharsort Map to be searched.
     * @return String of matched key.
     */
    public static String getKeyByValue(String value, Map<String, String>dictionarycharsort) {
        for (Map.Entry<String, String> entry : dictionarycharsort.entrySet()) {
            if (entry.getValue().equals(value)) {
                return entry.getKey();
            }
        }
        return null;
    }

    /**
     * Main method to start this class. Just calls to parse dictionary.
     * @param args not used.
     */
    public static void main(String[] args) {
        parseDictionary("dictionary.txt");
    }
}
