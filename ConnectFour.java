import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConnectFour {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Connect Four");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 800);
        frame.setLayout(new BorderLayout());

        JLabel statusLabel = new JLabel("Player 1's Turn (Red)");
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(6, 7));

        JButton[][] buttons = new JButton[6][7];
        boolean[] playerTurn = {true};

        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                buttons[row][col] = new JButton();
                buttons[row][col].setBackground(Color.WHITE);
                int finalCol = col;
                buttons[row][col].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        JButton clickedButton = (JButton) e.getSource();

                        for (int i = 5; i >= 0; i--) {
                            if (buttons[i][finalCol].getBackground() == Color.WHITE) {
                                buttons[i][finalCol].setBackground(playerTurn[0] ? Color.RED : Color.YELLOW);
                                if (checkWinner(buttons, i, finalCol, playerTurn[0] ? Color.RED : Color.YELLOW)) {
                                    statusLabel.setText(playerTurn[0] ? "Player 1 Wins!" : "Player 2 Wins!");
                                    disableButtons(buttons);
                                    return;
                                }

                                playerTurn[0] = !playerTurn[0];
                                statusLabel.setText(playerTurn[0] ? "Player 1's Turn (Red)" : "Player 2's Turn (Yellow)");
                                break;
                            }
                        }
                    }
                });
                gridPanel.add(buttons[row][col]);
            }
        }


        JButton resetButton = new JButton("Reset Game");
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetGame(buttons, statusLabel, playerTurn);
            }
        });


        frame.add(statusLabel, BorderLayout.NORTH);
        frame.add(gridPanel, BorderLayout.CENTER);
        frame.add(resetButton, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    private static boolean checkWinner(JButton[][] buttons, int row, int col, Color color) {
        return checkDirection(buttons, row, col, 0, 1, color) || // ჰორიზონტალური
                checkDirection(buttons, row, col, 1, 0, color) || // ვერტიკალური
                checkDirection(buttons, row, col, 1, 1, color) || // დიაგონალზე \
                checkDirection(buttons, row, col, 1, -1, color);  // დიაგონალზე /
    }

    private static boolean checkDirection(JButton[][] buttons, int row, int col, int rowDelta, int colDelta, Color color) {
        int count = 1 + countInDirection(buttons, row, col, rowDelta, colDelta, color)
                + countInDirection(buttons, row, col, -rowDelta, -colDelta, color);
        return count >= 4;
    }

    private static int countInDirection(JButton[][] buttons, int row, int col, int rowDelta, int colDelta, Color color) {
        int count = 0;
        int r = row + rowDelta, c = col + colDelta;
        while (r >= 0 && r < 6 && c >= 0 && c < 7 && buttons[r][c].getBackground() == color) {
            count++;
            r += rowDelta;
            c += colDelta;
        }
        return count;
    }

    private static void disableButtons(JButton[][] buttons) {
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                buttons[row][col].setEnabled(false);
            }
        }
    }

    private static void resetGame(JButton[][] buttons, JLabel statusLabel, boolean[] playerTurn) {
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                buttons[row][col].setBackground(Color.WHITE);
                buttons[row][col].setEnabled(true);
            }
        }
        playerTurn[0] = true;
        statusLabel.setText("Player 1's Turn (Red)");
    }
}
