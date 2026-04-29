package org.example;

import java.util.Random;

public class tictactoecomputermakes {

    public class TicTacToe {

        static char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };

        static char computerSymbol = 'O';

        public static void main(String[] args) {
            printBoard();
            computerMove();
            printBoard();
        }

        static void computerMove() {
            Random rand = new Random();
            int slot;

            while (true) {
                slot = rand.nextInt(9) + 1;

                int row = (slot - 1) / 3;
                int col = (slot - 1) % 3;

                if (board[row][col] == '-') {
                    board[row][col] = computerSymbol;
                    System.out.println("Computer placed at slot: " + slot);
                    break;
                }
            }
        }

        // Function to print board
        static void printBoard() {
            System.out.println("\nBoard:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
