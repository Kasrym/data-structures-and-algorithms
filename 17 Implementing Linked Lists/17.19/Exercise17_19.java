import java.util.Scanner;

/**
 * Launching point to create a buffer object and the logic to determine user input to function calls
 * @author Nicholas Webb
 * @version 2024-04-16
 */
public class Exercise17_19 {
    /**
     * Main method with user input logic for manipulating buffer.
     * @param args Not used.
     */
    public static void main(String[] args) {
        EdClone editor = new EdClone();
        System.out.println("Welcome to Webb Editor! If needed press h for help and \"q!\" to quit.");
        Scanner input = new Scanner(System.in);
        while (true) {
            String userInput = input.nextLine();
            if (userInput.equals("1")) {
                editor.goTop();
            } else if (userInput.equals("a")) {
                System.out.print("Enter the text you would like to add on the next line: ");
                editor.addLine(input.nextLine());
            } else if (userInput.equals("d")) {
                editor.deleteCurrentLine();
            } else if (userInput.equals("h")) {
                editor.help();
            } else if (userInput.equals("i")) {
                System.out.print("Enter the text you wish to insert above current line: ");
                editor.appendBefore(input.nextLine());
            } else if (userInput.matches("^g\\s*\\d+$")) {
                String[] parser = userInput.split("\\s");
                editor.goToLine(Integer.parseInt(parser[1]));
            } else if (userInput.equals("n")) {
                editor.numberToggle();
            } else if (userInput.equals("p")) {
                editor.printLine();
            } else if (userInput.equals("q!")) {
                editor.abortNoWrite();
                input.close();
                break;
            } else if (userInput.equals("w")) {
                System.out.print("Provide a file name that you would like contents saved as: ");
                editor.write(input.nextLine());
            } else if (userInput.equals("$")) {
                editor.goBottom();
            } else if (userInput.equals("-")) {
                editor.goUp();
            } else if (userInput.equals("+")) {
                editor.goDown();
            } else if (userInput.equals("=")) {
                editor.printCurrentLineNum();
            } else if (userInput.matches("^/\\s*.*$")) {
                String[] parser = userInput.split("\\s+(?=.+)", 2);
                editor.search(parser[1]);
            } else if (userInput.equals("#")) {
                editor.printData();
            } else {
                System.out.println("Invalid input entered. Try again or enter \"h\" for help.");
            }
        }
    }
}