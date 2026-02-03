package gui;

import player.Walker;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * This is the Brains of the entire program. It generates the main Window and allows input to be entered.
 * It loops through the input and goes forward when you click "Walk Next". At the end of all the walks 
 * Clicking "Results" will show the total walks, steps, and the averages for each direction over all the walks.
 * @author Nicholas Webb
 * @version 2024-02-23
 */
public class MainWindow extends JFrame {
    public final static int WINDOW_WIDTH = 500;
    public final static int WINDOW_HEIGHT = 500;
    private Walker walker;
    private List<Line> lines;
    private JButton resultsButton;
    private JButton startButton;
    private JButton walkButton;
    private JTextField textField;
    private int amountWalks;
    private int walked;
    private boolean results = false;

    /**
     * Constructor to create the JFrame Main Window.
     */
    public MainWindow() {
        setTitle("Random Walker");
        lines = new ArrayList<>();
        setupUI();
        // This is referring to the MainWindow. Sets window to center.
        this.setLocationRelativeTo(null);
    }

    /**
     * setupUI creates the Panel and Buttons/Text fields, with actionlisteners on the buttons
     * to move the logic forward.
     * @return void Nothing expected to be returned.
     */
    private void setupUI() {
        setSize(300, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        walker = new Walker(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);

        JPanel panel = new JPanel(new BorderLayout()){
            /**
             * Overrides JPanel's paintComponent. Calls to function drawPath to draw on the panel.
             */
            @Override
            protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawPath(g);
            }
        };
        // Sets background to Black for high contrast.
        panel.setBackground(Color.BLACK);

        // Instructions for what to enter into the text box and sets text to green.
        JLabel label = new JLabel("Enter how many walks then press begin!");
        label.setForeground(Color.GREEN);
        textField = new JTextField(10);

        // The three buttons that are used
        startButton = new JButton("Begin!!");
        walkButton = new JButton("Press to Walk");
        resultsButton = new JButton("Results");

        // Adds an ActionListenr to startButton. Resizes window, sets location to center of the screen
        // reads and parses the input to an integer. And updates Button to walkButton when completed.
        startButton.addActionListener(e -> {
            setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
            this.setLocationRelativeTo(null);
            try {
                amountWalks = Integer.parseInt(textField.getText());
            } catch (NumberFormatException ex) {
                ex.printStackTrace();
                this.dispose();
            }
            
            // Remove top two components
            panel.remove(label);
            panel.remove(textField);
            // update button
            panel.remove(startButton);
            panel.add(walkButton, BorderLayout.SOUTH);
        });

        /**
         * This action Listener is for the walkButton and controls the main logic. It checks if
         * there are more times to walk, and if so calls startRandomPath(). When hits 0, swaps button
         * to Results to proceed.
         */
        walkButton.addActionListener(e -> {
            this.setLocationRelativeTo(null);
            if (amountWalks !=0) {
                lines.clear();
                walker.resetWalker();
                startRandomPath();
                amountWalks--;
                walked++;
            }
            if (amountWalks == 0) {
                lines.clear();
                walker.resetWalker();
                panel.remove(walkButton);
                panel.add(resultsButton, BorderLayout.SOUTH);
                pack();
                setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
            }
        });

        // This button resizes the window and displays the results.
        resultsButton.addActionListener(e -> {
            setSize(400, 300);
            results = true;
            panel.removeAll();
            panel.revalidate();
        });


        // Initilizes JPanel on startup.
        panel.add(label, BorderLayout.NORTH);
        panel.add(textField, BorderLayout.CENTER);
        panel.add(startButton, BorderLayout.SOUTH);
        
        // Adds JPanel to MainWindow's Frame. and sets it to be visible.
        add(panel);
        setVisible(true);
    }

    /**
     * Method to walk a random path, checking to see if the Walker has reached
     * the origin again.
     * @return void Nothing expected to be returned.
     */
    private void startRandomPath() {
        walkButton.setEnabled(false); // Disable the button during animation
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                do {
                    int direction = (int) (Math.random() * 4);
                    walker.move(direction);
                    addLine(walker.getXPrev(), walker.getYPrev(), walker.getX(), walker.getY());
                } while(!walker.reachedOrigin());
                ((Timer) e.getSource()).stop();
                walkButton.setEnabled(true); // Re-enable the button after animation
            }
        });
        timer.start();
    }

    /**
     * Method to create a new Line and add to the ArrayList for PaintComponent to draw all lines.
     * @param x1 Previous x coord.
     * @param y1 Previous y coord.
     * @param x2 New x coord.
     * @param y2 New y coord.
     * @return void Nothing expected to be returned.
     */
    public void addLine(int x1, int y1, int x2, int y2) {
        lines.add(new Line(x1, y1, x2, y2));
    }

    /**
     * Method drawPath called from JPanel to update panel.
     * @param g Graphics object passed from JPanel.
     */
    private void drawPath(Graphics g) {
        // Checks state of program, draws line if its not time for results
        if (!results) {
            // Draws Circle at origin to show starting point.
            g.setColor(Color.YELLOW);
             // Calculate the circle's bounding box
            int circleX = WINDOW_WIDTH / 2 - 2; // Centered horizontally
            int circleY = WINDOW_HEIGHT / 2 - 2; // Centered vertically
            int diameter = 5;

            // Draw a filled circle
            g.fillOval(circleX, circleY, diameter, diameter);

            // Draws all the lines that are saved in the ArrayList
            g.setColor(Color.RED);
            for (Line line : lines) {
                    g.drawLine(line.x1, line.y1, line.x2, line.y2);
                    repaint();
            }
            // Draws text onto the string to track data.
            g.setColor(Color.WHITE);
            g.drawString("Walk #: " + walked, 100, 30);
            g.drawString("Total Steps: " + walker.getSteps(), 100, WINDOW_HEIGHT - 140);
            g.drawString("Up Steps:       " + walker.getUp(), 100, WINDOW_HEIGHT - 125);
            g.drawString("Down Steps:  " + walker.getDown(), 100, WINDOW_HEIGHT - 110);
            g.drawString("Left Steps:  " + walker.getLeft(), 100, WINDOW_HEIGHT - 95);
            g.drawString("Right Steps: " + walker.getRight(), 100, WINDOW_HEIGHT - 80);
            repaint();
        }
        // Prints average step results if results set to true.
        if (results) {
            g.setColor(Color.GREEN);
            g.drawString("Total Walks: " + walked, 100, 100);
            g.drawString("Total steps: " + walker.getTotalSteps(), 100, 115);
            g.drawString(String.format("%s%.2f", "Average Up Steps: ", (double)walker.getTotalUp() / walked), 100, 130);
            g.drawString(String.format("%s%.2f", "Average Down Steps: ", (double)walker.getTotalDown() / walked), 100, 145);
            g.drawString(String.format("%s%.2f", "Average Left Steps: ", (double)walker.getTotalLeft() / walked), 100, 160);
            g.drawString(String.format("%s%.2f", "Average Right Steps: ", (double)walker.getTotalRight() / walked), 100, 175);
        }
        
    }

    


}
