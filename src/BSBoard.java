import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class BSBoard {
    private final int BOARD_SIZE = 10;
    private final int[] SHIPS = {5, 4, 3, 3, 2};
    public final int MAX_SHIPS_TILES = 17;
    public final int EMPTY_VAL = 0;
    public final int HIT_VAL = -1;
    public int[][] board = new int[BOARD_SIZE][BOARD_SIZE];

    public BSBoard() {
        placeShips();
    }

    private void placeShips() {
        Random rand = new Random();
        for (int ship = 0; ship < SHIPS.length; ship++) {
            boolean isPlaced = false;
            while (!isPlaced) {
                boolean isVertical = rand.nextInt(2) == 1;
                ArrayList<Integer[]> validPlacements = getValidPlacements(SHIPS[ship], isVertical);
                if (!validPlacements.isEmpty()) {
                    Integer[] placement = validPlacements.get(rand.nextInt(validPlacements.size()));
                    System.out.println(Arrays.toString(placement));
                    makePlacement(placement, SHIPS[ship], ship, isVertical);
                    isPlaced = true;
                }
            }
        }
    }

    private ArrayList<Integer[]> getValidPlacements(int shipSize, boolean isVertical) {
        ArrayList<Integer[]> validPlacements = new ArrayList<Integer[]>();
        if (isVertical) {
            for (int row = 0; row <= BOARD_SIZE - shipSize; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    int window = 0;
                    for (int i = 0; i < shipSize; i++) {
                        window += board[row + i][col];
                    }
                    if (window == EMPTY_VAL) {
                        validPlacements.add(new Integer[]{row, col});
                    }
                }
            }
        } else {
            // Horizontal placement
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col <= BOARD_SIZE - shipSize; col++) {
                    int window = 0;
                    for (int i = 0; i < shipSize; i++) {
                        window += board[row][col + i];
                    }
                    if (window == EMPTY_VAL) {validPlacements.add(new Integer[]{row, col});}
                }
            }
        }
        return validPlacements;
    }

    private void makePlacement(Integer[] placement, int shipSize, int shipIndex, boolean isVertical) {
        if (isVertical) {
            for (int i = 0; i < shipSize; i++) {
                board[placement[0] + i][placement[1]] = shipIndex + 1;
            }
        } else {
            // horizontal
            for (int i = 0; i < shipSize; i++) {
                board[placement[0]][placement[1] + i] = shipIndex + 1;
            }
        }
    }

    public boolean isSunk(int shipIndex) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] == shipIndex) {return false;}
            }
        }
        return true;
    }

    public void printBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j <board.length; j++) {
                System.out.print(board[i][j]);
            }
            System.out.print("\n");
        }
    }
}

