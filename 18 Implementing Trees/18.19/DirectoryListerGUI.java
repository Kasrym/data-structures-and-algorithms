import javax.swing.*;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Clone of LS or DIR to allow a user to select a directory, and recursively
 * lists all directory files and files with their filename, last modification, and size
 * @author Nicholas Webb
 * @version 2024-04-19
 */
public class DirectoryListerGUI extends JFrame {

    private final JTextArea textArea;

    /**
     * Default constructor to create the DirectoryListerGUI frame, and panels. Using JFileChooser
     * it allows the user to select the directory and then updates the pane to the results field and
     * calls the method listFiles() to recurse through all subfolders.
     */
    public DirectoryListerGUI() {
        super("Directory Lister");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        JFileChooser fileChooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
        fileChooser.setDialogTitle("Select Directory");
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int userSelection = fileChooser.showDialog(this, "Select");
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File selectedDirectory = fileChooser.getSelectedFile();
            listFiles(selectedDirectory, 0);
        }
    }

    /**
     * Recursive method listFiles to travel the depth of the file tree from a specific
     * directory calling this method recursively for every directory. When it encounteres
     * a file it lists the name, modification, and size. The output is indented based upon
     * the depth for readability.
     * @param directory Directory file to read
     * @param depth The level of depth from the root node.
     */
    private void listFiles(File directory, int depth) {
        if (!directory.exists() || !directory.isDirectory()) {
            textArea.setText("Invalid directory path");
            return;
        }

        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("   ");
        }

        textArea.append(indent.toString() + "Listing files in directory: " + directory.getAbsolutePath() + "\n");
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    textArea.append(indent.toString() + "[DIRECTORY] " + file.getName() + "\n");
                    listFiles(file, depth + 1);
                } else {
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    textArea.append(indent.toString() + file.getName() + " | Modified: " + dateFormat.format(new Date(file.lastModified())) + " | Size: " + file.length() + " bytes\n");
                }
            }
        }
    }

    /**
     * Main method to create the window using Swing and setting it to visible.
     * @param args not used.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DirectoryListerGUI().setVisible(true));
    }
}
