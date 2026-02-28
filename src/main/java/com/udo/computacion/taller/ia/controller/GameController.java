/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.udo.computacion.taller.ia.controller;

import com.udo.computacion.taller.ia.model.Board;
import com.udo.computacion.taller.ia.model.IAPlayer;
import com.udo.computacion.taller.ia.model.Move;
import com.udo.computacion.taller.ia.model.Player;
import com.udo.computacion.taller.ia.view.GameFrame;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Timer;

/**
 *
 * @author lerb
 */
import javax.swing.*;
import java.awt.event.*;

public class GameController {

    private final Board board;
    private final Player human;
    private final IAPlayer ai;
    private final GameFrame frame;

    private boolean humanTurn = true;
    private int humanScore = 0;
    private int aiScore = 0;

    public GameController(int size) {

        board = new Board(size);
        human = new Player('U');
        ai = new IAPlayer('A');

        frame = new GameFrame(size);
        frame.getBoardPanel().setBoard(board);
        frame.getBoardPanel().addMouseListener(new MouseHandler());

        frame.setVisible(true);
    }

    private boolean isGameOver() {
        int totalSquares = (board.getSize() - 1) * (board.getSize() - 1);
        return humanScore + aiScore == totalSquares;
    }

    private void showWinner() {

        String message;

        if (humanScore > aiScore)
            message = "¡Ganaste! 🎉\n" + humanScore + " - " + aiScore;
        else if (aiScore > humanScore)
            message = "La IA ganó 🤖\n" + humanScore + " - " + aiScore;
        else
            message = "Empate 😮\n" + humanScore + " - " + aiScore;

        JOptionPane.showMessageDialog(frame, message);
    }

    private void processIAMove() {

        if (humanTurn) return;

        Move move = ai.chooseMove(board);
        if (move == null) return;

        int completed = (move.TYPE == Move.Type.HORIZONTAL)
                ? board.placeHorizontal(move.row, move.col, ai.getId())
                : board.placeVertical(move.row, move.col, ai.getId());

        if (completed > 0) aiScore += completed;

        frame.repaint();

        if (isGameOver()) {
            showWinner();
            return;
        }

        if (completed > 0) {
            new Timer(2000, e -> {
                ((Timer)e.getSource()).stop();
                processIAMove();
            }).start();
        } else {
            humanTurn = true;
            frame.getTurnLabel().setText("Turno: Humano");
        }
    }

    private class MouseHandler extends MouseAdapter {

        @Override
        public void mouseClicked(MouseEvent e) {

            if (!humanTurn) return;

            int size = board.getSize();
            int spacing = frame.getBoardPanel().getWidth() / size;

            int x = e.getX();
            int y = e.getY();

            char[][] h = board.getHorizontal();
            char[][] v = board.getVertical();

            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size - 1; c++) {

                    int px = c * spacing;
                    int py = r * spacing;

                    if (Math.abs(y - py) < 10 &&
                        Math.abs(x - (px + spacing / 2)) < spacing / 2) {

                        if (h[r][c] == '\0') {

                            int completed = board.placeHorizontal(r, c, human.getId());
                            if (completed > 0) humanScore += completed;

                            frame.repaint();

                            if (isGameOver()) {
                                showWinner();
                                return;
                            }

                            if (completed == 0) {
                                humanTurn = false;
                                frame.getTurnLabel().setText("Turno: IA");

                                new Timer(2000, ev -> {
                                    ((Timer)ev.getSource()).stop();
                                    processIAMove();
                                }).start();
                            }
                            return;
                        }
                    }
                }
            }

            for (int r = 0; r < size - 1; r++) {
                for (int c = 0; c < size; c++) {

                    int px = c * spacing;
                    int py = r * spacing;

                    if (Math.abs(x - px) < 10 &&
                        Math.abs(y - (py + spacing / 2)) < spacing / 2) {

                        if (v[r][c] == '\0') {

                            int completed = board.placeVertical(r, c, human.getId());
                            if (completed > 0) humanScore += completed;

                            frame.repaint();

                            if (isGameOver()) {
                                showWinner();
                                return;
                            }

                            if (completed == 0) {
                                humanTurn = false;
                                frame.getTurnLabel().setText("Turno: IA");

                                new Timer(2000, ev -> {
                                    ((Timer)ev.getSource()).stop();
                                    processIAMove();
                                }).start();
                            }
                            return;
                        }
                    }
                }
            }
        }
    }
}
