import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe extends JFrame implements ActionListener {
    JButton[] buttons = new JButton[9];
    boolean xTurn = true;
    JLabel status;

    public TicTacToe() {
        setTitle("Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Status label
        status = new JLabel("Player X's Turn", SwingConstants.CENTER);
        status.setFont(new Font("Arial", Font.BOLD, 18));
        add(status, BorderLayout.NORTH);

        // Button grid
        JPanel grid = new JPanel();
        grid.setLayout(new GridLayout(3, 3));
        Font font = new Font("Arial", Font.BOLD, 40);

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(font);
            buttons[i].addActionListener(this);
            grid.add(buttons[i]);
        }

        add(grid, BorderLayout.CENTER);

        // Reset button
        JButton reset = new JButton("New Game");
        reset.addActionListener(e -> resetGame());
        add(reset, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton btn = (JButton) e.getSource();
        if (!btn.getText().equals(""))//check button empty or not
            return;

        btn.setText(xTurn ? "X" : "O");
        btn.setForeground(xTurn ? Color.BLUE : Color.RED);
        status.setText("Player " + (xTurn ? "O" : "X") + "'s Turn");

        if (checkWin()) {
            status.setText("Player " + (xTurn ? "X" : "O") + " Wins!");
        } else if (isFull()) {
            status.setText("Draw Game!");
        }

        xTurn = !xTurn;//exchange player
    }

    boolean checkWin() {
        int[][] winPos = {
                { 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
                { 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
                { 0, 4, 8 }, { 2, 4, 6 }
        };

        for (int[] pos : winPos) {
            String a = buttons[pos[0]].getText();
            String b = buttons[pos[1]].getText();
            String c = buttons[pos[2]].getText();

            if (!a.equals("") && a.equals(b) && b.equals(c)) {
                // Highlight winning buttons
                buttons[pos[0]].setBackground(Color.PINK);
                buttons[pos[1]].setBackground(Color.PINK);
                buttons[pos[2]].setBackground(Color.PINK);
                disableButtons();
                return true;
            }
        }
        return false;
    }

    boolean isFull() {
        for (JButton b : buttons) {
            if (b.getText().equals(""))
                return false;
        }
        return true;
    }

    void disableButtons() {
        for (JButton b : buttons) {
            b.setEnabled(false);
        }
    }

    void resetGame() {
        for (JButton b : buttons) {
            b.setText("");
            b.setEnabled(true);
            b.setBackground(null); // Reset background
            b.setForeground(Color.BLACK); // Reset text color
        }
        xTurn = true;
        status.setText("Player X's Turn");
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}
