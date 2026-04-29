package org.example;

public class tictactoe1continuousturns {

    public class TicTacToe {

        static boolean isHumanTurn = true;
        static boolean gameOver = false;
        static char[][] board = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };
        private static scanner sc;
        private static char symbol;

        public static void main(String[] args) {

            while (!gameOver) {

                printBoard();

                if (isHumanTurn) {
                    System.out.println("Player X turn:");
                } else {
                    System.out.println("Player O turn:");
                }

                // Check win or draw
                if (checkWin()) {
                    printBoard();
                    System.out.println("Game Over! " + (isHumanTurn ? "Player X" : "Player O") + " wins!");
                    gameOver = true;
                } else if (checkDraw()) {
                    printBoard();
                    System.out.println("Game Draw!");
                    gameOver = true;
                } else {
                    // Switch turn
                    isHumanTurn = !isHumanTurn;
                }
            }

        }

        static void playerMove(scanner sc, char symbol) {
            TicTacToe.sc = sc;
            TicTacToe.symbol = symbol;
            int row = 0, col = 0;
            while (true) {
                System.out.print("Enter row (0-2): ");
                System.out.print("Enter col (0-2): ");

                if (board[row][col] == ' ') {
                    board[row][col] = symbol;
                    break;
                } else {
                    System.out.println("Cell already taken. Try again.");
                }
            }
        }

        static boolean checkWin() {
            // Rows & Columns
            for (int i = 0; i < 3; i++) {
                if (board[i][0] != ' ' &&
                        board[i][0] == board[i][1] &&
                        board[i][1] == board[i][2])
                    return true;

                if (board[0][i] != ' ' &&
                        board[0][i] == board[1][i] &&
                        board[1][i] == board[2][i])
                    return true;
            }

            // Diagonals
            if (board[0][0] != ' ' &&
                    board[0][0] == board[1][1] &&
                    board[1][1] == board[2][2])
                return true;

            if (board[0][2] != ' ' &&
                    board[0][2] == board[1][1] &&
                    board[1][1] == board[2][0])
                return true;

            return false;
        }

        static boolean checkDraw() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == ' ')
                        return false;
                }
            }
            return true;
        }

        static void printBoard() {
            System.out.println("\nBoard:");
            for (int i = 0; i < 3; i++) {
                System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            }
            System.out.println();
        }
    }
}
