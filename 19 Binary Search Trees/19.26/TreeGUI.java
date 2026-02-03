import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Represents a node in a binary search tree. Allows user to input data
 * into the tree, searches if key is found. And to draw upon request.
 * @author Nicholas Webb
 * @version 2024-04-24
 */
class Node {
    int key;
    LinkedList duplicates;
    Node left, right;

    /**
     * Constructs a new node with the given key.
     * @param key The key value of the node.
     */
    public Node(int key) {
        this.key = key;
        this.duplicates = new LinkedList();
        this.left = null;
        this.right = null;
    }
}

/**
 * Represents a node in a linked list.
 */
class LinkedListNode {
    int data;
    LinkedListNode next;

    /**
     * Constructs a new linked list node with the given data.
     * @param data The data value of the node.
     */
    public LinkedListNode(int data) {
        this.data = data;
        this.next = null;
    }
}

/**
 * Represents a linked list.
 */
class LinkedList {
    LinkedListNode head;

    /**
     * Constructs a new linked list.
     */
    public LinkedList() {
        this.head = null;
    }

    /**
     * Inserts a new node with the given data at the end of the linked list.
     * @param data The data value to be inserted.
     */
    public void insert(int data) {
        LinkedListNode newNode = new LinkedListNode(data);
        if (head == null) {
            head = newNode;
        } else {
            LinkedListNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }
}

/**
 * Represents the GUI for displaying and interacting with a binary search tree.
 */
public class TreeGUI extends JFrame {
    private DrawPanel drawPanel;
    private JTextField inputField;
    private BST bst;

    /**
     * Constructs a new TreeGUI object.
     */
    public TreeGUI() {
        bst = new BST();
        initializeUI();
    }

    /**
     * Initializes the user interface components.
     */
    private void initializeUI() {
        setTitle("Binary Search Tree");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        JButton addButton = new JButton("Add");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String inputText = inputField.getText();
                try {
                    int key = Integer.parseInt(inputText);
                    bst.insert(key);
                    inputField.setText("");
                    drawPanel.repaint();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TreeGUI.this, "Please enter a valid integer.");
                }
            }
        });
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String inputText = inputField.getText();
                try {
                    int key = Integer.parseInt(inputText);
                    Node result = bst.search(key);
                    if (result != null) {
                        drawPanel.setSearchedNode(result);
                    } else {
                        JOptionPane.showMessageDialog(TreeGUI.this, "Node not found.");
                    }
                    drawPanel.repaint();
                    inputField.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TreeGUI.this, "Please enter a valid integer.");
                }
            }
        });
        inputPanel.add(searchButton, BorderLayout.WEST);

        JButton drawButton = new JButton("Draw");
        drawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                drawPanel.repaint();
                resizeFrame();
            }
        });
        inputPanel.add(drawButton, BorderLayout.SOUTH);

        drawPanel = new DrawPanel();
        JScrollPane scrollPane = new JScrollPane(drawPanel);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(inputPanel, BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        pack();
    }

    /**
     * Resizes the frame to fit the entire tree.
     */
    private void resizeFrame() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Rectangle rect = bst.calculateBounds();
        int width = Math.min(screenSize.width - 100, rect.width + 100);
        int height = Math.min(screenSize.height - 100, rect.height + 100);
        setSize(width, height);
    }

    /**
     * Represents the panel for drawing the binary search tree.
     */
    private class DrawPanel extends JPanel {
        private final int NODE_RADIUS = 20;
        private final int VERTICAL_GAP = 60;
        private Node searchedNode;

        /**
         * Sets the node to be highlighted as searched.
         * @param node The node to be highlighted.
         */
        public void setSearchedNode(Node node) {
            this.searchedNode = node;
        }

        /**
         * Creates and draws the screen recursively.
         */
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (bst.root != null) {
                drawNode(g, bst.root, getWidth() / 2, 30, getWidth() / 4);
            }
        }

        /**
         * Draws a node and its children recursively.
         * @param g       The Graphics object to draw on.
         * @param node    The current node to draw.
         * @param x       The x-coordinate of the center of the node.
         * @param y       The y-coordinate of the center of the node.
         * @param xOffset The horizontal offset for drawing child nodes.
         */
        private void drawNode(Graphics g, Node node, int x, int y, int xOffset) {
            if (node == searchedNode) {
                g.setColor(Color.RED);
                g.fillOval(x - NODE_RADIUS, y - NODE_RADIUS, 2 * NODE_RADIUS, 2 * NODE_RADIUS);
            } else {
                g.setColor(Color.BLACK);
                g.drawOval(x - NODE_RADIUS, y - NODE_RADIUS, 2 * NODE_RADIUS, 2 * NODE_RADIUS);
            }
            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(node.key), x - 5, y + 5);
            if (node.duplicates.head != null) {
                g.drawString("D", x + 10, y - 15);
            }
            if (node.left != null) {
                int xLeft = x - xOffset;
                int yLeft = y + VERTICAL_GAP;
                g.setColor(Color.BLACK);
                g.drawLine(x, y, xLeft, yLeft);
                drawNode(g, node.left, xLeft, yLeft, xOffset / 2);
            }
            if (node.right != null) {
                int xRight = x + xOffset;
                int yRight = y + VERTICAL_GAP;
                g.setColor(Color.BLACK);
                g.drawLine(x, y, xRight, yRight);
                drawNode(g, node.right, xRight, yRight, xOffset / 2);
            }
        }
    }

    /**
     * Represents a binary search tree.
     */
    class BST {
        Node root;

        /**
         * Constructs an empty binary search tree.
         */
        public BST() {
            this.root = null;
        }

        /**
         * Inserts a new node with the given key into the binary search tree.
         * @param key The key value of the node to be inserted.
         */
        public void insert(int key) {
            if (root == null) {
                root = new Node(key);
            } else {
                insertRecursive(root, key);
            }
        }

        /**
         * Recursively inserts a new node with the given key into the binary search tree.
         * If the key already exists in the tree, it adds the key to the duplicates list.
         * @param node The current node being evaluated.
         * @param key  The key value of the node to be inserted.
         */
        private void insertRecursive(Node node, int key) {
            if (key == node.key) {
                node.duplicates.insert(key);
            } else if (key < node.key) {
                if (node.left != null) {
                    insertRecursive(node.left, key);
                } else {
                    node.left = new Node(key);
                }
            } else {
                if (node.right != null) {
                    insertRecursive(node.right, key);
                } else {
                    node.right = new Node(key);
                }
            }
        }

        /**
         * Searches for a node with the given key in the binary search tree.
         * @param key The key value to search for.
         * @return The node with the given key if found, null otherwise.
         */
        public Node search(int key) {
            return searchRecursive(root, key);
        }

        /**
         * Recursively searches for a node with the given key in the binary search tree.
         * @param node The current node being evaluated.
         * @param key  The key value to search for.
         * @return The node with the given key if found, null otherwise.
         */
        private Node searchRecursive(Node node, int key) {
            if (node == null || node.key == key) {
                return node;
            }
            if (key < node.key) {
                return searchRecursive(node.left, key);
            } else {
                return searchRecursive(node.right, key);
            }
        }

        /**
         * Calculates the bounding rectangle of the entire tree.
         * @return The bounding rectangle of the entire tree.
         */
        public Rectangle calculateBounds() {
            Rectangle rect = new Rectangle();
            if (root != null) {
                calculateBoundsRecursive(root, rect, 0, 0);
            }
            return rect;
        }

        /**
         * Recursively calculates the bounding rectangle of the entire tree.
         * @param node The current node being evaluated.
         * @param rect The bounding rectangle to update.
         * @param x    The x-coordinate of the current node.
         * @param y    The y-coordinate of the current node.
         */
        private void calculateBoundsRecursive(Node node, Rectangle rect, int x, int y) {
            if (node == null) {
                return;
            }
            if (x < rect.x) {
                rect.x = x;
            }
            if (y < rect.y) {
                rect.y = y;
            }
            if (x > rect.width) {
                rect.width = x;
            }
            if (y > rect.height) {
                rect.height = y;
            }
            calculateBoundsRecursive(node.left, rect, x - 50, y + 60);
            calculateBoundsRecursive(node.right, rect, x + 50, y + 60);
        }
    }

    /**
     * Main method to start the program.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                TreeGUI treeGUI = new TreeGUI();
                treeGUI.setVisible(true);
            }
        });
    }
}
