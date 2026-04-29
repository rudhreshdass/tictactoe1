package org.example;

public class tictactoe1checkwinning {
    public class TicTacToe {

        static char[][] board = new char[3][3];

        /**
         * Entry point of the program. Tests the win-check logic.
         */
        public static void main(String[] args) {
            // Example setup: A winning row for 'X'
            board[0][0] = 'X'; board[0][1] = 'X'; board[0][2] = 'X';

            System.out.println("Has 'X' won? " + hasWon('X'));
        }

        /**
         * Checks all possible winning patterns (rows, columns, diagonals)
         * for the given symbol.
         *
         * @param symbol Player symbol ('X' or 'O')
         * @return true if a win is detected, false otherwise.
         */
        static boolean hasWon(char symbol) {
            // 1. Check Rows
            for (int i = 0; i < 3; i++) {
                if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                    return true;
                }
            }

            // 2. Check Columns
            for (int j = 0; j < 3; j++) {
                if (board[0][j] == symbol && board[1][j] == symbol && board[2][j] == symbol) {
                    return true;
                }
            }

            // 3. Check Main Diagonal (Top-left to Bottom-right)
            if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
                return true;
            }

            // 4. Check Anti-Diagonal (Top-right to Bottom-left)
            if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
                return true;
            }

            return false;
        }
    }
}
