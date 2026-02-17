package com.udo.computacion.taller.ia.model;
public class Board {

    private final int size;
    private final boolean[][] horizontal;
    private final boolean[][] vertical;
    private final char[][] squares;

    public Board(int size) {
        this.size = size;
        this.horizontal = new boolean[size][size - 1];
        this.vertical = new boolean[size - 1][size];
        this.squares = new char[size - 1][size - 1];
    }

    public int getSize() {
        return size;
    }

    public boolean placeHorizontal(int row, int col, char player) {
        if (!horizontal[row][col]) {
            horizontal[row][col] = true;
            return checkSquareCompletion(row, col, true, player);
        }
        return false;
    }

    public boolean placeVertical(int row, int col, char player) {
        if (!vertical[row][col]) {
            vertical[row][col] = true;
            return checkSquareCompletion(row, col, false, player);
        }
        return false;
    }

    private boolean checkSquareCompletion(int row, int col, boolean isHorizontal, char player) {
        boolean completed = false;

        if (isHorizontal) {
            if (row > 0
                    && horizontal[row][col]
                    && vertical[row - 1][col]
                    && vertical[row - 1][col + 1]
                    && horizontal[row - 1][col]) {
                squares[row - 1][col] = player;
                completed = true;
            }

            if (row < size - 1
                    && horizontal[row][col]
                    && vertical[row][col]
                    && vertical[row][col + 1]
                    && horizontal[row + 1][col]) {
                squares[row][col] = player;
                completed = true;
            }
        } else {
            if (col > 0
                    && vertical[row][col]
                    && horizontal[row][col - 1]
                    && horizontal[row + 1][col - 1]
                    && vertical[row][col - 1]) {
                squares[row][col - 1] = player;
                completed = true;
            }

            if (col < size - 1
                    && vertical[row][col]
                    && horizontal[row][col]
                    && horizontal[row + 1][col]
                    && vertical[row][col + 1]) {
                squares[row][col] = player;
                completed = true;
            }
        }

        return completed;
    }

    public char[][] getSquares() {
        return squares;
    }

    public boolean[][] getHorizontal() {
        return horizontal;
    }

    public boolean[][] getVertical() {
        return vertical;
    }
}
