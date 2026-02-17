package com.udo.computacion.taller.ia.view;

import com.udo.computacion.taller.ia.model.Board;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseListener;
import javax.swing.JPanel;

public class BoardPanel extends JPanel {

    
    private Board board;

    
    public void setBoard(Board board) {
        this.board = board;
    }

    public void setBoardListener(MouseListener listener) {
        addMouseListener(listener);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (board == null) {
            return;
        }
        
        int size = board.getSize();
        int spacing = getWidth() / size;
        
        boolean[][] h = board.getHorizontal();
        boolean[][] v = board.getVertical();
        char [][] sq = board.getSquares();
        
        for (int r = 0; r < size-1; r++) {
            for (int c = 0; c < size-1; c++) {
                if (sq[r][c] != '\0') {
                    g.setColor(sq[r][c] == 'U'? Color.CYAN : Color.PINK);
                    g.fillRect(c*spacing+10, r*spacing+10, spacing-20, spacing-20);
                }
            }
        }
        g.setColor(Color.BLACK);
        
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size-1; c++) {
                if (h[r][c]) {
                    g.fillRect(c*spacing+10, r*spacing+10, spacing-20, 6);
                }
            }
        }
        for (int r = 0; r < size-1; r++) {
            for (int c = 0; c < size; c++) {
                if (v[r][c]) {
                    g.fillRect(c*spacing+10, r*spacing+10, 6, spacing-20);
                }
            }
        }

        // Dibujar puntos
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                g.fillOval(c * spacing+5, r * spacing+5, 12, 12);
            }
        }
    }
}
