import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

/**
 * This program creates a shortest path between two words input by the user. The program is crafted
 * to prompt for the character count used, allow for the dictionary of that size to be printed, and then
 * ask the user to input two words and prints the shortest path or a message if not able to.
 * @author Nicholas Webb
 * @version 2024-03-23
 */
public class Exercise14_22 {
    private static ArrayList<String> dictionary = new ArrayList<>();

    /**
     * Method to read from the dictionary file and generates a hashmap of nodes and adjacency 
     * and a dictionary in an ArrayList to be able to print out all the words selected to choose from.
     * @param filePath Path to the file
     * @param letters Integer number for the amount of chars to use when building the Nodes and the dictionary.
     * @return Map of nodes and adjancency nodes.
     */
    private static Map<String, List<String>> buildGraphFromFile(String filePath, int letters) {
        Map<String, List<String>> graph = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String word;
            while ((word = br.readLine()) != null) {
                if (word.length() == letters) {
                    graph.put(word, new ArrayList<>());
                    dictionary.add(word);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (String word1 : graph.keySet()) {
            for (String word2 : graph.keySet()) {
                if (!word1.equals(word2) && isOneSubstitutionAway(word1, word2)) {
                    graph.get(word1).add(word2);
                }
            }
        }
        return graph;
    }

    /**
     * Method for going through each word and checking how many character differences.
     * @param word1 String word1
     * @param word2 String word2
     * @return boolean true if only one difference
     */
    private static boolean isOneSubstitutionAway(String word1, String word2) {
        int diffCount = 0;
        for (int i = 0; i < word1.length(); i++) {
            if (word1.charAt(i) != word2.charAt(i)) {
                diffCount++;
            }
        }
        return diffCount == 1;
    }

    /**
     * Method for traveling the shortest path based on BFS algorithm.
     * @param graph Map of nodes
     * @param start start or current node
     * @param target target node
     * @return List<String> of shortest path
     */
    private static List<String> shortestPath(Map<String, List<String>> graph, String start, String target) {
        Queue<Node> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        List<String> path = new ArrayList<>();

        queue.add(new Node(start, new ArrayList<>(Arrays.asList(start))));
        visited.add(start);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            String currentWord = current.word;
            List<String> currentPath = current.path;

            if (currentWord.equals(target)) {
                path = currentPath;
                break;
            }

            for (String neighbor : graph.get(currentWord)) {
                if (!visited.contains(neighbor)) {
                    List<String> newPath = new ArrayList<>(currentPath);
                    newPath.add(neighbor);
                    queue.add(new Node(neighbor, newPath));
                    visited.add(neighbor);
                }
            }
        }

        return path;
    }

    /**
     * Main method to target file, and asks user for the count of chars for the words to use
     * and then asks the user to input words and calls to build the graph and print the shortest path.
     * @param args Not used.
     */
    public static void main(String[] args) {
        String filePath = "dictionary.txt";
        String startWord;
        String targetWord;
        int letters;
        System.out.print("Enter a number for the amount of letters for the words: ");
        Scanner input = new Scanner(System.in);
        letters = Integer.parseInt(input.nextLine());
        Map<String, List<String>> graph = buildGraphFromFile(filePath, letters);

        System.out.print(String.format("Would you like to see the dictionary with %d letters?(y/n): ", letters));
        String prompt = input.nextLine().toLowerCase();
        if (prompt.equals("y")) {
            System.out.println(String.format("Dictionary with %d letters: ", letters));
            for (String word : dictionary) {
                System.out.print(String.format("%s ", word));
            }
            System.out.print("\n\n");
        } else System.out.print("\n");

        do {
            System.out.print("Enter your starting word to transform from: ");
            startWord = input.nextLine();
            if (!graph.containsKey(startWord)) System.out.println(String.format("%s is not in the current graph.\n", startWord));
        } while (!graph.containsKey(startWord));
        do {
            System.out.print(String.format("Enter word that you want to transform %s into: ", startWord));
            targetWord = input.nextLine();
            if (!graph.containsKey(targetWord)) System.out.println(String.format("%s is not in the current graph.\n", targetWord));
        } while(!graph.containsKey(targetWord));

        List<String> sequence = shortestPath(graph, startWord, targetWord);

        if (sequence != null && !sequence.isEmpty()) {
            System.out.println(String.join(" -> ", sequence));
        } else {
            System.out.println(String.format("No transformation from %s to %s is possible.", startWord, targetWord));
        }

        input.close();
    }

    /**
     * Class for a node that keeps track of the word and Path.
     */
    static class Node {
        String word;
        List<String> path;

        /**
         * Constructor to create a node
         * @param word String for the word
         * @param path Path to the word
         */
        Node(String word, List<String> path) {
            this.word = word;
            this.path = path;
        }
    }
}
