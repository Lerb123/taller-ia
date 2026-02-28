package com.udo.computacion.taller.ia.view;

import com.udo.computacion.taller.ia.model.Board;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseListener;
import javax.swing.JPanel;

import javax.swing.*;
import java.awt.*;

public class BoardPanel extends JPanel {

    private Board board;

    public void setBoard(Board board) {
        this.board = board;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (board == null) return;

        int size = board.getSize();
        int spacing = getWidth() / size;

        char[][] h = board.getHorizontal();
        char[][] v = board.getVertical();
        char[][] sq = board.getSquares();

        // Dibujar cuadros
        for (int r = 0; r < size - 1; r++) {
            for (int c = 0; c < size - 1; c++) {
                if (sq[r][c] != '\0') {
                    g.setColor(sq[r][c] == 'U' ? Color.CYAN : Color.PINK);
                    g.fillRect(c * spacing + 10, r * spacing + 10,
                               spacing - 20, spacing - 20);
                }
            }
        }

        // Líneas horizontales
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size - 1; c++) {
                if (h[r][c] != '\0') {
                    g.setColor(h[r][c] == 'U' ? Color.BLUE : Color.RED);
                    g.fillRect(c * spacing + 10, r * spacing + 10,
                               spacing - 20, 6);
                }
            }
        }

        // Líneas verticales
        for (int r = 0; r < size - 1; r++) {
            for (int c = 0; c < size; c++) {
                if (v[r][c] != '\0') {
                    g.setColor(v[r][c] == 'U' ? Color.BLUE : Color.RED);
                    g.fillRect(c * spacing + 10, r * spacing + 10,
                               6, spacing - 20);
                }
            }
        }

        // Puntos
        g.setColor(Color.BLACK);
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                g.fillOval(c * spacing + 5, r * spacing + 5, 12, 12);
            }
        }
    }
}

