package com.udo.computacion.taller.ia.model;

import java.util.ArrayList;
import java.util.List;

public class IAPlayer extends Player {

    public IAPlayer(char id) {
        super(id);
    }

    public Move chooseMove(Board board) {

        char[][] h = board.getHorizontal();
        char[][] v = board.getVertical();
        int size = board.getSize();

        // Buscar jugada que complete cuadro
        for (int r = 0; r < size - 1; r++) {
            for (int c = 0; c < size - 1; c++) {

                int missing = 0;
                Move candidate = null;

                if (h[r][c] == '\0') {
                    missing++;
                    candidate = new Move(r, c, Move.Type.HORIZONTAL);
                }
                if (h[r + 1][c] == '\0') {
                    missing++;
                    candidate = new Move(r + 1, c, Move.Type.HORIZONTAL);
                }
                if (v[r][c] == '\0') {
                    missing++;
                    candidate = new Move(r, c, Move.Type.VERTICAL);
                }
                if (v[r][c + 1] == '\0') {
                    missing++;
                    candidate = new Move(r, c + 1, Move.Type.VERTICAL);
                }

                if (missing == 1) {
                    return candidate;
                }
            }
        }

        // Si no hay jugada ganadora, elegir primera libre
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size - 1; c++) {
                if (h[r][c] == '\0') {
                    return new Move(r, c, Move.Type.HORIZONTAL);
                }
            }
        }

        for (int r = 0; r < size - 1; r++) {
            for (int c = 0; c < size; c++) {
                if (v[r][c] == '\0') {
                    return new Move(r, c, Move.Type.VERTICAL);
                }
            }
        }

        return null;
    }
}
