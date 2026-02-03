import javax.swing.SwingUtilities;
import gui.MainWindow;

/**
 * This is the entry point to run the swing Window. This program asks the user to input the number of times to walk a random
 * path. The path is drawn with the information about the directions and steps taken on the path. The pathing terminates
 * when the pathing returns to the origin.
 * @author Nicholas Webb
 * @version 2024-02-23
 */
public class Main{
    /**
     * Main Method to create MainWindow.
     * @param args not used.
     */
    public static void main(String[] args) {
        // Makes the Swing environment threadsafe and calls MainWindow.
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MainWindow();
            }
        });      
    }
}