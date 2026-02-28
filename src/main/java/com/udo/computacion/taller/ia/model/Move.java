package com.udo.computacion.taller.ia.model;

public class Move {

    public enum Type {
        HORIZONTAL, VERTICAL
    }

    public final int row;
    public final int col;
    public final Type TYPE;

    public Move(int row, int col, Type type) {
        this.row = row;
        this.col = col;
        this.TYPE = type;
    }
}

