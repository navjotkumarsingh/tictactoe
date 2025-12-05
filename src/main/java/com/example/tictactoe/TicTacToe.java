package com.example.tictactoe;

import java.util.Scanner;

public class TicTacToe {

    private static final char EMPTY = ' ';
    private static final int SIZE = 3;

    private final char[][] board = new char[SIZE][SIZE];
    private char currentPlayer = 'X';

    public TicTacToe() {
        // Initialize board with spaces
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    public void play() {
        Scanner scanner = new Scanner(System.in);
        boolean gameOver = false;

        System.out.println("=== Tic Tac Toe ===");
        System.out.println("Player 1: X | Player 2: O");
        System.out.println("Enter row and column between 1 and 3.\n");

        while (!gameOver) {
            printBoard();
            System.out.println("Player " + currentPlayer + ", it's your turn.");

            int row = -1, col = -1;

            // Get valid move
            while (true) {
                System.out.print("Enter row (1-3): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next(); // clear invalid
                    continue;
                }
                row = scanner.nextInt() - 1;

                System.out.print("Enter column (1-3): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next();
                    continue;
                }
                col = scanner.nextInt() - 1;

                if (isValidMove(row, col)) {
                    break;
                } else {
                    System.out.println("Invalid move. Cell is occupied or out of range. Try again.");
                }
            }

            makeMove(row, col);

            if (hasWinner()) {
                printBoard();
                System.out.println("🎉 Player " + currentPlayer + " wins!");
                gameOver = true;
            } else if (isBoardFull()) {
                printBoard();
                System.out.println("It's a draw!");
                gameOver = true;
            } else {
                switchPlayer();
            }

            if (gameOver) {
                System.out.print("Play again? (y/n): ");
                String again = scanner.next();
                if (again.equalsIgnoreCase("y")) {
                    resetBoard();
                    currentPlayer = 'X';
                    gameOver = false;
                } else {
                    System.out.println("Thanks for playing!");
                }
            }
        }

        scanner.close();
    }

    private void printBoard() {
        System.out.println();
        System.out.println("  1   2   3");
        for (int i = 0; i < SIZE; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < SIZE; j++) {
                System.out.print(board[i][j] == EMPTY ? " " : board[i][j]);
                if (j < SIZE - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (i < SIZE - 1) {
                System.out.println(" ---+---+---");
            }
        }
        System.out.println();
    }

    private boolean isValidMove(int row, int col) {
        return row >= 0 && row < SIZE &&
               col >= 0 && col < SIZE &&
               board[row][col] == EMPTY;
    }

    private void makeMove(int row, int col) {
        board[row][col] = currentPlayer;
    }

    private boolean hasWinner() {
        // Check rows
        for (int i = 0; i < SIZE; i++) {
            if (board[i][0] != EMPTY &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < SIZE; j++) {
            if (board[0][j] != EMPTY &&
                board[0][j] == board[1][j] &&
                board[1][j] == board[2][j]) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] != EMPTY &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {
            return true;
        }

        if (board[0][2] != EMPTY &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) {
            return true;
        }

        return false;
    }

    private boolean isBoardFull() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    private void resetBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    public static void main(String[] args) {
        new TicTacToe().play();
    }
}
