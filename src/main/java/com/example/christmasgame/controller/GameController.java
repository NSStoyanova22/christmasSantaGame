package com.example.christmasgame.controller;

import com.example.christmasgame.model.GameModel;
import com.example.christmasgame.view.GameView;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import java.awt.event.ActionEvent;

public class GameController {
    private final GameModel model;
    private final GameView view;
    private final Timer timer;
    private boolean leftPressed;
    private boolean rightPressed;

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
        this.timer = new Timer(20, this::updateGame);
        configureKeyboard();
    }

    public void start() {
        view.requestFocusInWindow();
        timer.start();
    }

    private void updateGame(ActionEvent ignored) {
        model.update(leftPressed, rightPressed);
        view.repaint();
    }

    private void configureKeyboard() {
        InputMap inputMap = view.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = view.getActionMap();

        inputMap.put(KeyStroke.getKeyStroke("pressed LEFT"), "leftPressed");
        inputMap.put(KeyStroke.getKeyStroke("released LEFT"), "leftReleased");
        inputMap.put(KeyStroke.getKeyStroke("pressed RIGHT"), "rightPressed");
        inputMap.put(KeyStroke.getKeyStroke("released RIGHT"), "rightReleased");
        inputMap.put(KeyStroke.getKeyStroke("pressed R"), "restart");

        actionMap.put("leftPressed", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                leftPressed = true;
            }
        });
        actionMap.put("leftReleased", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                leftPressed = false;
            }
        });
        actionMap.put("rightPressed", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                rightPressed = true;
            }
        });
        actionMap.put("rightReleased", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                rightPressed = false;
            }
        });
        actionMap.put("restart", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                model.reset();
                view.repaint();
            }
        });
    }
}
