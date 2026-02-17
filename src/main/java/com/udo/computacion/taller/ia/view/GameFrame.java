package com.udo.computacion.taller.ia.view;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class GameFrame extends JFrame {

    private final BoardPanel boardPanel;
    private JLabel turnLabel = new JLabel("Turno: Humano");

    

    public JLabel getTurnLabel() {
        return turnLabel;
    }
    public GameFrame(int size) {
        setTitle("Juego de Puntos");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        boardPanel = new BoardPanel();
        add(boardPanel, BorderLayout.CENTER);
        add(turnLabel, BorderLayout.SOUTH);
    }

    public BoardPanel getBoardPanel() {
        return boardPanel;
    }
}
