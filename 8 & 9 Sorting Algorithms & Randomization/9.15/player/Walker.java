package player;

import gui.MainWindow;

/**
 * Walker class -- Creates the object that walks around the screen and tracks movements and position.
 * @author Nicholas Webb
 * @version 2024-02-23
 */
public class Walker {
    private int x, y; // Current position
    private int xPrev, yPrev; // previous position
    private int originX, originY; // Origin
    private int steps; // Counter for movements
    private int up;
    private int down;
    private int left;
    private int right;
    private static int totalUp = 0;
    private static int totalDown = 0;
    private static int totalLeft = 0;
    private static int totalRight = 0;
    private static int totalSteps = 0;

    /**
     * Constructor to create initial walker object.
     * @param x Sets origin to pass in X value.
     * @param y Sets origin to passed in Y value.
     */
    public Walker(int x, int y) {
        this.x = this.originX = x;
        this.y = this.originY = y;
        this.steps = 0;
    }

    /**
     * Method for move. Increments and decrements y and x according to direction.
     * @param direction Direction to move.
     */
    public void move(int direction) {
        // Stores previous spot before move.
        xPrev = x;
        yPrev = y;

        int nextX = x;
        int nextY = y;
        // Switch to move and increment current and total steps direction.
        switch (direction) {
            case 0: // up
                nextY -= 10;
                this.up++;
                totalUp++;
                break;
            case 1: // down
                nextY += 10;
                this.down++;
                totalDown++;
                break;
            case 2: // left
                nextX -= 10;
                this.left++;
                totalLeft++;
                break;
            case 3: // right
                nextX += 10;
                this.right++;
                totalRight++;
                break;
        }

        // Checks to ensure in bounds. if not x and y are reverted back from saved value.
        if (nextX >= 100 && nextX < MainWindow.WINDOW_WIDTH - 100 &&
            nextY >= 50 && nextY < MainWindow.WINDOW_HEIGHT - 150) {
                x = nextX;
                y = nextY;
        }
        steps++;
        totalSteps++;
    }

    /**
     * Method reachedOrigin checks to see if Walker is at the origin.
     * @return True if at Origin, false otherwise.
     */
    public boolean reachedOrigin() {
        return x == originX && y == originY;
    }

    /**
     * Method to reset Walker, to reuse object for a new walk.
     * @return void Nothing expected to be returned.
     */
    public void resetWalker() {
        this.x = this.originX;
        this.x = this.originY;
        this.up = 0;
        this.down = 0;
        this.left = 0;
        this.right = 0;
        this.steps = 0;
    }

    /**
     * Getter method to return value of X.
     * @return x position.
     */
    public int getX() {
        return x;
    }

    /**
     * Getter method to return value of Y.
     * @return y position.
     */
    public int getY() {
        return y;
    }

    /**
     * Getter method to return previous X position's value.
     * @return xPrev
     */
    public int getXPrev() {
        return xPrev;
    }

    /**
     * Getter method to return previous Y position's value.
     * @return yPrev
     */
    public int getYPrev() {
        return yPrev;
    }

    /**
     * Getter method to return current steps for this run.
     * @return steps taken this walk.
     */
    public int getSteps() {
        return steps;
    }

    /**
     * Getter for Total Steps to return all steps from all walks completed on this object.
     * @return totalSteps
     */
    public int getTotalSteps() {
        return totalSteps;
    }

    /**
     * Getter for returning amount of times Walker moved up.
     * @return up
     */
    public int getUp() {
        return up;
    }

    /**
     * Getter for returning amount of times Walker moved down.
     * @return down
     */
    public int getDown() {
        return down;
    }

    /**
     * Getter for returning amount of times Walker moved left.
     * @return left
     */
    public int getLeft() {
        return left;
    }

    /**
     * Getter for returning amount of times Walker moved right.
     * @return right
     */
    public int getRight() {
        return right;
    }

    /**
     * Getter for amount of times total Walker moved up for all walks.
     * @return totalUp
     */
    public int getTotalUp() {
        return totalUp;
    }

    /**
     * Getter for amount of times total Walker moved down for all walks.
     * @return totalDown
     */
    public int getTotalDown() {
        return totalDown;
    }

    /**
     * Getter for amount of times total Walker moved left for all walks.
     * @return totalLeft
     */
    public int getTotalLeft() {
        return totalLeft;
    }

    /**
     * Getter for amount of times total Walker moved right for all walks.
     * @return totalRight
     */
    public int getTotalRight() {
        return totalRight;
    }
}
