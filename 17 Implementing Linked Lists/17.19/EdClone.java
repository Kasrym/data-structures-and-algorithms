import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;

/**
 * My implementation of a clone of ed
 * @author Nicholas Webb
 * @version 2024-04-16
 */
public class EdClone {
    private MyLinkedList<String> lines;
    private boolean enabled = false;
    private int currentLineIndex;
    private int characters;
    private int totalLines;

    /**
     * Constructor to create an editor
     */
    public EdClone() {
        lines = new MyLinkedList<>();
        currentLineIndex = -1;
        characters = 0;
        totalLines = 0;
    }

    /**
     * Method to go to the top of the editor
     */
    public void goTop() {
        currentLineIndex = 0;
        System.out.println("At the top of file.");
    }

    /**
     * Method to add a line after current line
     * @param line to be added.
     */
    public void addLine(String line) {
        if (currentLineIndex == -1) {
            lines.add(line);
            currentLineIndex = 0;
            totalLines++;
            characters += line.length();
        } else {
            lines.add(currentLineIndex + 1, line);
            currentLineIndex++;
            totalLines++;
            characters += line.length();
        }
        if (enabled) {
            numberToggle();
            numberToggle();
            System.out.println("Updated line numbers by toggling.");
        }
    }

    /**
     * Method to delete current line and sets currentline back 1 to prevent going out of bounds.
     */
    public void deleteCurrentLine() {
        if (currentLineIndex != -1 && currentLineIndex < lines.size()) {
            String deletedLine = lines.remove(currentLineIndex);
            characters -= deletedLine.length();
            totalLines--;
            System.out.println(String.format("Line %d has been deleted.", (currentLineIndex + 1)));
            currentLineIndex--;
        } else {
            System.out.println("No current line to delete.");
        }
    }

    /**
     * Method to print help commands
     */
    public void help() {
        System.out.println(String.format("%-8s%-40s", "Command", "Function"));  
        System.out.println(String.format("%-8s%-40s", "1", "Go to the top.")); 
        System.out.println(String.format("%-8s%-40s", "a", "Add text after current line until. on its own line"));  
        System.out.println(String.format("%-8s%-40s", "d", "Delete current line."));
        System.out.println(String.format("%-8s%-40s", "h", "Get help."));
        System.out.println(String.format("%-8s%-40s", "i", "Like append, but add lines before current line."));
        System.out.println(String.format("%-8s%-40s", "g num", "Go to a numbered line."));
        System.out.println(String.format("%-8s%-40s", "n", "Toggle whether line numbers are displayed."));
        System.out.println(String.format("%-8s%-40s", "p", "Print current line."));
        System.out.println(String.format("%-8s%-40s", "q!", "Abort without write."));
        System.out.println(String.format("%-8s%-40s", "w", "Write file to disk.")); 
        System.out.println(String.format("%-8s%-40s", "$", "Go to the last line."));
        System.out.println(String.format("%-8s%-40s", "-", "Go up one line."));  
        System.out.println(String.format("%-8s%-40s", "+", "Go down one line."));  
        System.out.println(String.format("%-8s%-40s", "=", "Print current line number."));
        System.out.println(String.format("%-8s%-40s", "/ text", "Search forward for a pattern."));
        System.out.println(String.format("%-8s%-40s", "#", "Print number of lines and characters in file."));
    }

    /**
     * Appends line before current line
     * @param line to be inserted above current line
     */
    public void appendBefore(String line) {
        if (currentLineIndex == -1) {
            System.out.println("No current line.");
            return;
        }
        lines.add(currentLineIndex, line);
        totalLines++;
        characters += line.length();
        if (enabled) {
            numberToggle();
            numberToggle();
            System.out.println("Updated number lines by toggling.");
        }
    }

    /**
     * Goes to a specific line number if it exists
     * @param lineNum integer of line number
     */
    public void goToLine(int lineNum) {
        if (lineNum >=1 && lineNum <= totalLines) {
            currentLineIndex = lineNum - 1;
            System.out.println("Now currently on line " + (currentLineIndex + 1));
        } else {
            System.out.println("Invalid line number.");
        }
    }

    /**
     * Toggles numbers on the lines on and off
     */
    public void numberToggle() {
        if (lines.isEmpty()) {
            System.out.println("No lines to toggle numbering.");
            return;
        }
        if (lines.get(0).matches("^\\d+\\s*.*") && enabled == true) {
            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.matches("^\\d+\\s*.*$")) {
                    lines.set(i, line.split("\\s+(?=.+)" ,2)[1]);
                }
            }
            System.out.println("Line number disabled.");
            enabled = false;
        } else {
            for (int i = 0; i < lines.size(); i++) {
                lines.set(i, (i+1) + " " + lines.get(i));
            }
            System.out.println("Line number enabled.");
            enabled = true;
        }
    }

    /**
     * Prints the current line if it exists
     */
    public void printLine() {
        if (currentLineIndex != -1 && currentLineIndex < lines.size()) {
            System.out.println(lines.get(currentLineIndex));
        } else {
            System.out.println("No current line.");
        }
    }

    /**
     * Quit function without writing to a file, and resets editor before closing.
     */
    public void abortNoWrite() {
        lines.clear();
        currentLineIndex = -1;
        characters = 0;
        totalLines = 0;
        System.out.println("Aborted without writiting. Editor closing, thank you for using!");
    }

    /**
     * Writes Buffer to file name supplied by a user.
     * @param fileName to save buffer to.
     */
    public void write(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            Iterator<String> itr = lines.iterator();
            while (itr.hasNext()) {
                String line = itr.next();
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Content written to file: " + fileName);
        } catch (IOException e) {
            System.out.println("An error occured while writing to file " + e.getMessage());
        }
    }

    /**
     * Goes to the bottom of buffer
     */
    public void goBottom() {
        if (!lines.isEmpty()) {
            currentLineIndex = lines.size() - 1;
            System.out.println("At bottom of file.");
        } else {
            System.out.println("No lines in the file.");
        }
    }

    /**
     * Goes up one linen in buffer
     */
    public void goUp() {
        if (currentLineIndex > 0) {
            currentLineIndex--;
        } else {
            System.out.println("Already at the top of the file.");
        }
    }

    /**
     * Goes down one line in buffer
     */
    public void goDown() {
        if (currentLineIndex < lines.size() - 1) {
            currentLineIndex++;
        } else {
            System.out.println("Already at the bottom of the file.");
        }
    }

    /**
     * Prints current line in buffer.
     */
    public void printCurrentLineNum() {
        if (currentLineIndex != -1) {
            int lineNumber = currentLineIndex + 1;
            System.out.println("Current line number: " + lineNumber);
        } else {
            System.out.println("No current line.");
        }
    }

    /**
     * Searches for a user specified pattern in the buffer.
     * @param pattern to be searched
     */
    public void search(String pattern) {
        if (pattern == null || pattern.isEmpty()) {
            System.out.println("Invalid search pattern.");
            return;
        }
        boolean found = false;
        Iterator<String> itr = lines.iterator();
        int currentLine = currentLineIndex;
        while (itr.hasNext()) {
            String line = itr.next();
            if (line.contains(pattern)) {
                found = true;
                System.out.println("Pattern found at line " + (currentLine) + ": " + line);
                break;
            }
            currentLine++;
        }
        if (!found) {
            System.out.println("Pattern not found.");
        } 
    }

    /** 
     * Prints metrics of the lines and character count as well as current status in buffer.
     */
    public void printData() {
        System.out.println("Total lines: " + totalLines);
        System.out.println("Total characters: " + characters);
        if (!lines.isEmpty()) {
            System.out.println("Current line index: " + (currentLineIndex + 1));
            System.out.println("Current line: " + lines.get(currentLineIndex));
        } else {
            System.out.println("No lines in the file.");
        }
    }
}
