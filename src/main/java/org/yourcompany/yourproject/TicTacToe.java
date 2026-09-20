package org.yourcompany.yourproject;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;



public class TicTacToe {
    int boardWidth = 600;
    int boardHeight = 650; //50px for the text panel on top
    int playerXScore = 0;
    int playerOScore = 0;

    JFrame frame = new JFrame("Tic Tac Toe");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();
    JButton retryButton = new JButton("Retry");
    JLabel scoreLabel = new JLabel();

    JButton[][] board = new JButton[3][3];
    String playerX = "X";
    String playerO = "O";
    String currentPlayer = playerX; // Start with player X

    boolean gameOver = false;
    int turns = 0;
    
    @SuppressWarnings("StringEquality")
     TicTacToe() {
        // Constructor to set up the game window
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Set up the text panel
        textLabel.setBackground(Color.darkGray);
        textLabel.setForeground(Color.white);
        textLabel.setFont(new Font("Arial", Font.BOLD, 50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Tic Tac Toe");
        textLabel.setOpaque(true);
       
        // Set up the score label
        scoreLabel.setBackground(Color.DARK_GRAY);
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        scoreLabel.setHorizontalAlignment(JLabel.CENTER);
        scoreLabel.setOpaque(true);
        scoreLabel.setText("Score: 0 - 0");


        // Set up the retry button
        retryButton.setBackground(Color.white);
        retryButton.setForeground(Color.darkGray);
        retryButton.setFont(new Font("Arial", Font.BOLD, 20));
        retryButton.setFocusable(false);
        retryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetGame();
            }
        });

        // Add the text panel to the frame 
        textPanel.setLayout(new BorderLayout());
        textPanel.setBackground(Color.darkGray);
        textPanel.setOpaque(true);
        textPanel.add(textLabel, BorderLayout.CENTER);
        textPanel.add(retryButton, BorderLayout.EAST);
        textPanel.add(scoreLabel, BorderLayout.SOUTH);
        frame.add(textPanel, BorderLayout.NORTH);

        // Set up the board panel
        boardPanel.setLayout(new GridLayout(3,3 ));
        boardPanel.setBackground(Color.darkGray);
        frame.add(boardPanel);

        // Initialize the board buttons
        for (int r = 0; r < 3; r++) { 
            for (int c = 0; c < 3; c++){
                JButton tile = new JButton();
                board[r][c] = tile; // Store the button in the board array
                boardPanel.add(tile);

                tile.setBackground(Color.DARK_GRAY);
                tile.setForeground(Color.DARK_GRAY);
                tile.setFont(new Font("Arial", Font.BOLD, 120));
                tile.setFocusable(false);
                tile.setOpaque(true);
               // tile.setText(currentPlayer);

            // Add action listener to the button
               tile.addActionListener(new ActionListener() {
                   public void actionPerformed(ActionEvent e) { // Handle button click
                         if (gameOver) return; // If the game is over, ignore clicks
                         JButton tile = (JButton) e.getSource(); // Get the button that was clicked
                         if (tile.getText() == "") { // Check if the button is empty
                            tile.setText(currentPlayer);
                            turns++;
                            checkWinner(); 
                            if (!gameOver) {
                              currentPlayer = currentPlayer == playerX ? playerO : playerX; // Switch player
                              textLabel.setText(currentPlayer + "´s turn");// Update the text label to show the current player's turn

                            }

                           
                         }

                        
                   }

               });


            }
        
        }
    }

    void checkWinner() {
        // Check rows for a winner
        for (int r = 0; r < 3; r++) {
            if (board[r][0].getText() == "") continue; // Skip empty rows

            if (board[r][0].getText() == board[r][1].getText() &&
                board[r][1].getText() == board[r][2].getText()) { // Check if all three buttons in the row are the same
                for (int i = 0; i < 3; i++) {
                    setWinner(board[r][i]);
                }      
                if (currentPlayer.equals(playerX)) {
                     playerXScore++;
                } else {
                    playerOScore++;
                }
                scoreLabel.setText("X: " + playerXScore + " | O: " + playerOScore);

                gameOver = true;
                return;
            }
        }

        // Check columns for a winner
        for (int c = 0; c < 3; c++) {
            if (board[0][c].getText() == "") continue; // Skip empty
            if (board[0][c].getText() == board[1][c].getText() &&
                board[1][c].getText() == board[2][c].getText()) { // Check if all three buttons in the column are the same
                for (int i = 0; i < 3; i++) {
                    setWinner(board[i][c]);
                }      
                if (currentPlayer.equals(playerX)) {
                     playerXScore++;
                } else {
                    playerOScore++;
                }
                scoreLabel.setText("X: " + playerXScore + " | O: " + playerOScore);
                gameOver = true;
                return;
            }
        }

        // Check diagonals for a winner
        if (board[0][0].getText() == board[1][1].getText() &&
            board[1][1].getText() == board[2][2].getText() &&
            board[0][0].getText() != "") { // Check if the diagonal from top-left to bottom-right has the same non-empty text
            for (int i = 0; i < 3; i++) {
                setWinner(board[i][i]);
            }      
            if (currentPlayer.equals(playerX)) {
                     playerXScore++;
                } else {
                    playerOScore++;
                }
                scoreLabel.setText("X: " + playerXScore + " | O: " + playerOScore);
                gameOver = true;
                return;
        }
        // Check the other diagonal
        if (board[0][2].getText() == board[1][1].getText() &&
            board[1][1].getText() == board[2][0].getText() &&
            board[0][2].getText() != "") { // Check if the diagonal from top-right to bottom-left has the same non-empty text
            for (int i = 0; i < 3; i++) {
                setWinner(board[i][2 - i]); // Set the winner for the diagonal from top-right to bottom-left
            }      
            if (currentPlayer.equals(playerX)) {
                playerXScore++;
           } else {
               playerOScore++;
           }
           scoreLabel.setText("X: " + playerXScore + " | O: " + playerOScore);
           gameOver = true;
           return;
        }

        // Check for a draw
        if (turns == 9) { 
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    setTie(board[r][c]); // Highlight all buttons in case of a draw
                }
            }
            gameOver = true;
        }

        
    }






    void setWinner(JButton tile) {
        tile.setBackground(Color.GRAY);
        tile.setOpaque(true);
        tile.setForeground(Color.GREEN); // Highlight the winning buttons
        textLabel.setText(currentPlayer + " is the Winner!"); // Update the text label to show the winner
    }

    void setTie(JButton tile) {
        tile.setBackground(Color.GRAY);
        tile.setOpaque(true);
        tile.setForeground(Color.YELLOW); // Highlight the buttons in case of a draw
        textLabel.setText("It's a Draw!"); // Update the text label to show that it's a draw

    }

    void resetGame() {
        gameOver = false;
        turns = 0;
        currentPlayer = playerX;
        textLabel.setText("Tic Tac Toe");
        
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c].setText("");
                board[r][c].setBackground(Color.DARK_GRAY);
                board[r][c].setForeground(Color.darkGray);
            }
        }
    }

}
