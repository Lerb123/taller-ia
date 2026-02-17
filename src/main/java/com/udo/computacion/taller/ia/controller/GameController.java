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
public class GameController {

    private final Board board;
    private final Player human;
    private final IAPlayer ai;
    private final GameFrame frame;
    private boolean humanTurn = true;

    public GameController(int size) {
        board = new Board(size);
        human = new Player('U');
        ai = new IAPlayer('A');

        frame = new GameFrame(size);
        frame.getBoardPanel().setBoard(board);
        frame.getBoardPanel().setBoardListener(new MouseHandler());
        frame.setVisible(true);
    }

    private void processHumanMove(int row, int col, Move.Type type) {
    boolean completed;

    if (type == Move.Type.HORIZONTAL) {
        completed = board.placeHorizontal(row, col, human.getId());
    } else {
        completed = board.placeVertical(row, col, human.getId());
    }

    frame.repaint();

    if (!completed) {
        humanTurn = false;
        frame.getTurnLabel().setText("Turno: IA");

        // ⏳ Esperar 2 segundos antes de mover la IA
        Timer timer = new Timer(2000, e -> {
            ((Timer) e.getSource()).stop();
            processIAMove();
        });
        timer.setRepeats(false);
        timer.start();
    }
}


    private void processIAMove() {
        if (humanTurn) {
            return;
        }

        Move move = ai.chooseMove(board);

        if (move == null) {
            return;
        }

        boolean completed;

        if (move.TYPE == Move.Type.HORIZONTAL) {
            completed = board.placeHorizontal(move.row, move.col, ai.getId());
        } else {
            completed = board.placeVertical(move.row, move.col, ai.getId());
        }

        frame.repaint();

        if (completed) {
            processIAMove(); // juega otra vez si completó cuadro
        } else {
            humanTurn = true;
            frame.getTurnLabel().setText("Turno: Humano");
        }
    }

    private class MouseHandler extends MouseAdapter {

        @Override
        public void mouseClicked(MouseEvent e) {
            if (!humanTurn) {
                return;
            }

            int size = board.getSize();
            int spacing = frame.getBoardPanel().getWidth() / size;

            int x = e.getX();
            int y = e.getY();

            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size - 1; c++) {
                    int px = c * spacing;
                    int py = r * spacing;

                    if (Math.abs(y - py) < 10 && Math.abs(x - (px + spacing / 2)) < spacing / 2) {
                        if (!board.getHorizontal()[r][c]) {
                            processHumanMove(r, c, Move.Type.HORIZONTAL);
                            return;
                        }
                    }
                }
            }

            for (int r = 0; r < size - 1; r++) {
                for (int c = 0; c < size; c++) {
                    int px = c * spacing;
                    int py = r * spacing;

                    if (Math.abs(x - px) < 10 && Math.abs(y - (py + spacing / 2)) < spacing / 2) {
                        if (!board.getVertical()[r][c]) {
                            processHumanMove(r, c, Move.Type.VERTICAL);
                            return;
                        }
                    }
                }
            }

        }
    }
}
