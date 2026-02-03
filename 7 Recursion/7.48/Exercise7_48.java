import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
/**
 * Class that walks files either adding Integers to a sum to display or reads in the next 
 * file and reads information from that file. After finished prints sum to console.
 * @author Nicholas Webb
 * @version 2024-02-05 
 */
public class Exercise7_48 {

    /**
     * Method to walk the files recursively checking for Integers, blank lines, and next file if it exists.
     * @param fileName Filename if it exists.
     * @return sum from current iteration of recursion
     */
    public static int walk(String fileName){
        int sum = 0;
        Scanner fileIn = null;
        try{
            // Creates a scanner object for current iteration of method.
            fileIn = new Scanner(new FileReader(fileName));

            // While condition sets base case for when there is no more lines pop function off stack and 
            // continue.
            while (fileIn.hasNextLine()) {
                String line = fileIn.nextLine();

                // Checks if line is empty and skips.
                if (line.trim().isEmpty()) continue;
                // Checks if line contains an Integer.
                if(line.matches("-?\\d+")){
                    sum += Integer.parseInt(line);
                } else {
                    // Calls the next line
                    sum += walk(line);
                }   
            }
        } catch( IOException e) {
            System.err.println("I/O ERROR!");
        } finally {
            // Closes scanner object for current Scanner when function popped from stack.
            if(fileIn != null) fileIn.close();
            
        }
        // Return sum to previous caller
        return sum;
    }
    /**
     * Main method to call recursive function walkFiles
     * @param args Command line arguments(not used).
     */
    public static void main(String[] args) {
        System.out.printf("With the final answer of %d\n", walk("Test1.txt"));
    }
}
 