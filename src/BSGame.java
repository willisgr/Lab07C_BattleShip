import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BSGame implements ActionListener {
    public static void main(String[] args) {
        BSGame game = new BSGame();
    }

    BSBoard board;
    BSFrame frame;
    int hitCount;
    int missCount;
    int totalMissCount;
    final int MAX_MISSES = 5;
    int strikeCount;
    final int MAX_STRIKES = 3;


    public BSGame() {
        this.board = new BSBoard();
        SwingUtilities.invokeLater(() -> {
            this.frame = new BSFrame();
            this.frame.addListener(this);
        });
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        Object source = ae.getSource();
        if (source instanceof BSTile tile) {
            makeMove(tile);
        } else if (source == frame.getQuit()) {
            int res = JOptionPane.showConfirmDialog(null, "Are you sure?");
            if (res == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        } else if (source == frame.getRestart()) {
            int res = JOptionPane.showConfirmDialog(null, "Are you sure?");
            if (res == JOptionPane.YES_OPTION) {
                restartGame();
            }
        }


    }

    public void restartGame() {
        this.board = new BSBoard();
        this.frame.resetBoard();
        hitCount = 0;
        strikeCount = 0;
        missCount = 0;
        totalMissCount = 0;
    }

    private void makeMove(BSTile tile) {
        int row = tile.getRow();
        int col = tile.getCol();
        if (board.board[row][col] != board.EMPTY_VAL) {
            setTileHit(tile);
            int shipIndex = board.board[row][col];
            board.board[row][col] = board.HIT_VAL;
            if (board.isSunk(shipIndex)) {
                String shipString = switch (shipIndex) {
                    case 1 -> "Aircraft Carrier";
                    case 2 -> "Battleship";
                    case 3 -> "Cruiser";
                    case 4 -> "Submarine";
                    default -> "Destroyer";
                };
                JOptionPane.showMessageDialog(null, "You sunk the " + shipString);
            }
            hitCount += 1;
            missCount = 0;
            frame.hitField.setText(String.valueOf(hitCount));
            frame.missField.setText(String.valueOf(missCount));
            if (hitCount == board.MAX_SHIPS_TILES) {
                JOptionPane.showMessageDialog(null, "You Win!");
                int res = JOptionPane.showConfirmDialog(null, "Play Again?");
                if (res == JOptionPane.YES_OPTION) {
                    restartGame();
                } else {
                    System.exit(0);
                }
            }
        } else {
            setTileMiss(tile);
            missCount += 1;
            totalMissCount += 1;
            frame.missField.setText(String.valueOf(missCount));
            frame.totalMissField.setText(String.valueOf(totalMissCount));
            if (missCount >= MAX_MISSES) {
                strikeCount += 1;
                missCount = 0;
                frame.strikeField.setText(String.valueOf(strikeCount));
                frame.missField.setText(String.valueOf(missCount));
            }
            if (strikeCount == MAX_STRIKES) {
                JOptionPane.showMessageDialog(null, "You Lose!");
                int res = JOptionPane.showConfirmDialog(null, "Play Again?");
                if (res == JOptionPane.YES_OPTION) {
                    restartGame();
                } else {
                    System.exit(0);
                }
            }
        }
    }

    private void setTileHit(BSTile tile) {
        tile.setText("X");
        tile.setForeground(Color.red);
        tile.removeActionListener(this);
    }
    private void setTileMiss(BSTile tile) {
        tile.setText("M");
        tile.setForeground(Color.yellow);
        tile.removeActionListener(this);
    }







}
