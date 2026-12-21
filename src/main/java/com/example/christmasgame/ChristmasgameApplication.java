package com.example.christmasgame;

import com.example.christmasgame.controller.GameController;
import com.example.christmasgame.model.GameModel;
import com.example.christmasgame.view.GameView;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Коледна игра „Дядо Коледа събира подаръци“.
 * Играчът се движи със стрелките, хваща подаръци и избягва въглища.
 * Проектът използва MVC: model пази състоянието, view рисува, controller управлява играта.
 */
public class ChristmasgameApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameModel model = new GameModel();
            GameView view = new GameView(model);
            GameController controller = new GameController(model, view);

            JFrame frame = new JFrame("Дядо Коледа събира подаръци");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(view);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            controller.start();
        });
    }
}
