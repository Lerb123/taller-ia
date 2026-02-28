package com.udo.computacion.taller.ia.view;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    private final BoardPanel boardPanel;
    private final JLabel turnLabel;

    public GameFrame(int size) {

        setTitle("Juego de Puntos");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        boardPanel = new BoardPanel();
        turnLabel = new JLabel("Turno: Humano", SwingConstants.CENTER);

        add(boardPanel, BorderLayout.CENTER);
        add(turnLabel, BorderLayout.SOUTH);
    }

    public BoardPanel getBoardPanel() { return boardPanel; }
    public JLabel getTurnLabel() { return turnLabel; }
}
