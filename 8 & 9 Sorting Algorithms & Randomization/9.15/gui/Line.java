package gui;

/**
 * Line Class just to track each line object to insert neatly into a List.
 * @author Nicholas Webb
 * @version 2024-02-23
 */
public class Line {
    int x1, y1, x2, y2;

    /**
     * Constructor to build a line.
     * @param x1 Previous x coord.
     * @param y1 Previous y coord.
     * @param x2 Current x coord.
     * @param y2 Current y coord.
     */
    public Line(int x1, int y1, int x2, int y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }
}