package com.udo.computacion.taller.ia.model;
public class Board {

    private final int size;
    private final char[][] horizontal;
    private final char[][] vertical;
    private final char[][] squares;

    public Board(int size) {
        this.size = size;
        this.horizontal = new char[size][size - 1];
        this.vertical = new char[size - 1][size];
        this.squares = new char[size - 1][size - 1];
    }

    public int getSize() {
        return size;
    }

    public int placeHorizontal(int row, int col, char player) {
        if (horizontal[row][col] == '\0') {
            horizontal[row][col] = player;
            return checkSquareCompletion(row, col, true, player);
        }
        return 0;
    }

    public int placeVertical(int row, int col, char player) {
        if (vertical[row][col] == '\0') {
            vertical[row][col] = player;
            return checkSquareCompletion(row, col, false, player);
        }
        return 0;
    }

    private int checkSquareCompletion(int row, int col, boolean isHorizontal, char player) {

        int completed = 0;

        if (isHorizontal) {

            if (row > 0 &&
                vertical[row - 1][col] != '\0' &&
                vertical[row - 1][col + 1] != '\0' &&
                horizontal[row - 1][col] != '\0') {

                if (squares[row - 1][col] == '\0') {
                    squares[row - 1][col] = player;
                    completed++;
                }
            }

            if (row < size - 1 &&
                vertical[row][col] != '\0' &&
                vertical[row][col + 1] != '\0' &&
                horizontal[row + 1][col] != '\0') {

                if (squares[row][col] == '\0') {
                    squares[row][col] = player;
                    completed++;
                }
            }

        } else {

            if (col > 0 &&
                horizontal[row][col - 1] != '\0' &&
                horizontal[row + 1][col - 1] != '\0' &&
                vertical[row][col - 1] != '\0') {

                if (squares[row][col - 1] == '\0') {
                    squares[row][col - 1] = player;
                    completed++;
                }
            }

            if (col < size - 1 &&
                horizontal[row][col] != '\0' &&
                horizontal[row + 1][col] != '\0' &&
                vertical[row][col + 1] != '\0') {

                if (squares[row][col] == '\0') {
                    squares[row][col] = player;
                    completed++;
                }
            }
        }

        return completed;
    }

    public char[][] getHorizontal() { return horizontal; }
    public char[][] getVertical() { return vertical; }
    public char[][] getSquares() { return squares; }
}
