import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeGUI extends JFrame implements ActionListener {

    private JButton[] buttons = new JButton[9];
    private boolean sTurn = true; // S starts first
    private int movesCount = 0;
    private JLabel statusLabel;

    public TicTacToeGUI() {
        setTitle(" Sami's Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Title and Instructions panel
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel titleLabel = new JLabel("Tic Tac Toe");
        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(titleLabel, BorderLayout.NORTH);

        statusLabel = new JLabel("Player S's turn");
        statusLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        titlePanel.add(statusLabel, BorderLayout.SOUTH);

        add(titlePanel, BorderLayout.NORTH);

        // Game board panel
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3, 5, 5));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        Font btnFont = new Font(Font.SANS_SERIF, Font.BOLD, 60);

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(btnFont);
            buttons[i].setFocusPainted(false);
            buttons[i].setBackground(new Color(230, 230, 230));
            buttons[i].setOpaque(true);
            buttons[i].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
            buttons[i].addActionListener(this);

            // Improve hover effect by setting rollover enabled and using mouse listener
            buttons[i].setRolloverEnabled(true);

            boardPanel.add(buttons[i]);
        }

        add(boardPanel, BorderLayout.CENTER);

        // Reset button panel
        JPanel resetPanel = new JPanel();
        resetPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        resetPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JButton resetButton = new JButton("Reset Game");
        resetButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        resetButton.setBackground(new Color(70, 130, 180));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFocusPainted(false);
        resetButton.setOpaque(true);
        resetButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(30, 90, 140), 2),
                BorderFactory.createEmptyBorder(5, 20, 5, 20)
        ));
        resetButton.addActionListener(e -> resetBoard());
        resetPanel.add(resetButton);

        add(resetPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null); // Center on screen
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton btnClicked = (JButton) e.getSource();

        if (!btnClicked.getText().equals("")) {
            // Button already clicked; ignore
            return;
        }

        btnClicked.setText(sTurn ? "S" : "O");
        btnClicked.setForeground(sTurn ? new Color(204, 0, 0) : new Color(0, 51, 153)); // Red for S, Blue for O
        movesCount++;

        if (checkForWin()) {
            JOptionPane.showMessageDialog(this,
                    "Player " + (sTurn ? "S" : "O") + " wins!",
                    "Game Over", JOptionPane.INFORMATION_MESSAGE);
            resetBoard();
        } else if (movesCount == 9) {
            JOptionPane.showMessageDialog(this,
                    "The game is a draw!",
                    "Game Over", JOptionPane.INFORMATION_MESSAGE);
            resetBoard();
        } else {
            sTurn = !sTurn; // Switch turns
            statusLabel.setText("Player " + (sTurn ? "S" : "O") + "'s turn");
        }
    }

    private boolean checkForWin() {
        String[] board = new String[9];

        for (int i = 0; i < 9; i++) {
            board[i] = buttons[i].getText();
        }

        // Check Rows
        for (int i = 0; i <= 6; i += 3) {
            if (!board[i].equals("") &&
                    board[i].equals(board[i + 1]) &&
                    board[i].equals(board[i + 2])) {
                highlightWinningCombo(i, i + 1, i + 2);
                return true;
            }
        }

        // Check Columns
        for (int i = 0; i <= 2; i++) {
            if (!board[i].equals("") &&
                    board[i].equals(board[i + 3]) &&
                    board[i].equals(board[i + 6])) {
                highlightWinningCombo(i, i + 3, i + 6);
                return true;
            }
        }

        // Check Diagonals
        if (!board[0].equals("") &&
                board[0].equals(board[4]) &&
                board[0].equals(board[8])) {
            highlightWinningCombo(0, 4, 8);
            return true;
        }

        if (!board[2].equals("") &&
                board[2].equals(board[4]) &&
                board[2].equals(board[6])) {
            highlightWinningCombo(2, 4, 6);
            return true;
        }

        return false;
    }

    private void highlightWinningCombo(int i1, int i2, int i3) {
        buttons[i1].setBackground(new Color(144, 238, 144)); // Light green
        buttons[i2].setBackground(new Color(144, 238, 144));
        buttons[i3].setBackground(new Color(144, 238, 144));
    }

    private void resetBoard() {
        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
            buttons[i].setBackground(new Color(230, 230, 230));
        }
        sTurn = true;
        movesCount = 0;
        statusLabel.setText("Player S's turn");
    }

    public static void main(String[] args) {
        // Run GUI in Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(() -> new TicTacToeGUI());
    }
}
