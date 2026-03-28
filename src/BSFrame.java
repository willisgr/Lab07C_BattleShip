import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class BSFrame extends JFrame {

    JPanel mainPanel, boardGrid, statsPanel, gameWrapper;
    JButton quitButton, restartButton;
    JLabel title, missLabel, totalMissLabel, hitLabel, strikeLabel;
    public JTextField missField, totalMissField, hitField, strikeField;

    Font titleFont = new Font("Sans-Serif", Font.BOLD, 40);
    Font contentFont = new Font("Sans-Serif", Font.BOLD, 30);

    public BSTile[][] tiles = new BSTile[10][10];

    public BSFrame() {
        setupMainPanel();
        setupBoard();
        setupMenuButtons();
        setFrameOptions();
    }

    private void setFrameOptions() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screen.width * .5);
        int height = (int) (screen.height * .6);
        this.setSize(width, height);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void setupMainPanel() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        title = new JLabel("Battle Ship", SwingConstants.CENTER);
        title.setFont(titleFont);
        mainPanel.add(title, BorderLayout.NORTH);
        this.add(mainPanel);
    }

    private void setupBoard() {
        gameWrapper = new JPanel();
        gameWrapper.setLayout(new BoxLayout(gameWrapper, BoxLayout.Y_AXIS));

        statsPanel = new JPanel(new GridLayout(4, 2));
        hitLabel = new JLabel("Hit Count:");
        hitField = new JTextField();
        hitField.setEditable(false);
        hitField.setText("0");
        totalMissLabel = new JLabel("Total Miss Count:");
        totalMissField = new JTextField();
        totalMissField.setEditable(false);
        totalMissField.setText("0");
        missLabel = new JLabel("Miss Count:");
        missField = new JTextField();
        missField.setEditable(false);
        missField.setText("0");
        strikeLabel = new JLabel("Strike Count:");
        strikeField = new JTextField();
        strikeField.setEditable(false);
        strikeField.setText("0");
        statsPanel.add(hitLabel);
        statsPanel.add(hitField);
        statsPanel.add(totalMissLabel);
        statsPanel.add(totalMissField);
        statsPanel.add(missLabel);
        statsPanel.add(missField);
        statsPanel.add(strikeLabel);
        statsPanel.add(strikeField);

        boardGrid = new JPanel(new GridLayout(10, 10));
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                tiles[row][col] = new BSTile(row, col);
                tiles[row][col].setText(" ~ ");
                tiles[row][col].setBackground(Color.BLUE);
                tiles[row][col].setForeground(Color.CYAN);
                boardGrid.add(tiles[row][col]);
            }
        }
        JPanel statsWrapper = new JPanel(new FlowLayout());
        statsWrapper.add(statsPanel);
        gameWrapper.add(statsWrapper);
        gameWrapper.add(boardGrid);
        mainPanel.add(gameWrapper, BorderLayout.CENTER);
    }

    private void setupMenuButtons() {
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        quitButton = new JButton("Quit");
        restartButton = new JButton("Restart");
        quitButton.setFont(contentFont);
        restartButton.setFont(contentFont);
        buttonPanel.add(restartButton);
        buttonPanel.add(quitButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    public void addListener(ActionListener al) {
        quitButton.addActionListener(al);
        restartButton.addActionListener(al);

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                tiles[row][col].addActionListener(al);
            }
        }
    }

    public void resetBoard() {
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                tiles[row][col].setEnabled(true);
                tiles[row][col].setForeground(Color.CYAN);
                tiles[row][col].setText(" ~ ");
            }
        }
        hitField.setText("0");
        missField.setText("0");
        strikeField.setText("0");
        totalMissField.setText("0");
    }

    public JButton getQuit() {
        return quitButton;
    }

    public JButton getRestart() {
        return restartButton;
    }

}
