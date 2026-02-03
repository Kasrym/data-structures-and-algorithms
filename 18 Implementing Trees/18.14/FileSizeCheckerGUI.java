import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

/**
 * Program to ask a user to select a directory using a browse button and 
 * inputting a file size to list recursively all directories and files with their sizes
 * using swing as the GUI.
 * @author Nicholas Webb
 * @version 2024-04-19
 */
public class FileSizeCheckerGUI extends JFrame {
    private JTextField directoryField;
    private JTextField sizeField;
    private JButton browseButton;
    private JButton checkButton;
    private JTextArea resultArea;

    /**
     * Default constructor to create the Window and creates the panel, non-editable text fields
     * and Buttons tied to the actionlisteners to Get a directory, and run the check.
     */
    public FileSizeCheckerGUI() {
        setTitle("File Size Checker");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1));

        directoryField = new JTextField();
        directoryField.setEditable(false);
        sizeField = new JTextField();
        browseButton = new JButton("Choose Directory");
        browseButton.addActionListener(new BrowseButtonListener());
        checkButton = new JButton("Check");
        checkButton.addActionListener(new CheckButtonListener());
        resultArea = new JTextArea();
        resultArea.setEditable(false);

        panel.add(new JLabel("Directory:"));
        panel.add(directoryField);
        panel.add(new JLabel("Minimum Size (bytes):"));
        panel.add(sizeField);
        panel.add(browseButton);
        panel.add(checkButton);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Method BrowseButtonListenr when Browse is clicked to use swing to open a
     * browser to allow user to select directory.
     */
    private class BrowseButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int option = fileChooser.showOpenDialog(FileSizeCheckerGUI.this);
            if (option == JFileChooser.APPROVE_OPTION) {
                directoryField.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        }
    }

    /**
     * CheckButtonListener to to check if input is valid and starts recursive call to 
     * method listFilesLargerThanSize using the user inputed path and threshold.
     */
    private class CheckButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String directoryPath = directoryField.getText();
            long minSize = Long.parseLong(sizeField.getText());
            if (directoryPath.isEmpty() || minSize <= 0) {
                JOptionPane.showMessageDialog(FileSizeCheckerGUI.this, "Please provide valid inputs.");
                return;
            }
            resultArea.setText("");
            listFilesLargerThanSize(new File(directoryPath), minSize);
        }
    }

    /**
     * Method to list files with absolute path and the size if the file meets the threshold
     * @param directory Directory to path down
     * @param minSize minimum size threshold
     */
    public void listFilesLargerThanSize(File directory, long minSize) {
        if (directory.isDirectory()) {
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        listFilesLargerThanSize(file, minSize);
                    } else {
                        if (file.length() > minSize) {
                            resultArea.append("File: " + file.getAbsolutePath() + " - Size: " + file.length() + " bytes\n");
                        }
                    }
                }
            }
        }
    }

    /**
     * Main method to initialize swing frame and create a new FileSizeCheckerGUI element and sets it to visible.
     * @param args Not used
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FileSizeCheckerGUI gui = new FileSizeCheckerGUI();
            gui.setVisible(true);
        });
    }
}
