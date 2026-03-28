import javax.swing.*;

public class BSTile extends JButton {
    private int row;
    private int col;

    public BSTile(int row, int col) {
        super();
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return this.row;
    }

    public int getCol() {
        return this.col;
    }
}
