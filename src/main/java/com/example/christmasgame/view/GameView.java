package com.example.christmasgame.view;

import com.example.christmasgame.model.FallingItem;
import com.example.christmasgame.model.GameModel;
import com.example.christmasgame.model.ItemType;
import com.example.christmasgame.model.Player;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class GameView extends JPanel {

    private final GameModel model;
    private BufferedImage background;
    private BufferedImage santa;
    private BufferedImage coal;
    private final BufferedImage[] gifts = new BufferedImage[3];

    public GameView(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(GameModel.WIDTH, GameModel.HEIGHT));
        setFocusable(true);
        loadImages();
    }

    private void loadImages() {
        try {
            background = ImageLoader.load("background.png");
            santa = ImageLoader.load("santa.png");
            coal = ImageLoader.load("coal.png");
            gifts[0] = ImageLoader.load("redgift.png");
            gifts[1] = ImageLoader.load("bluegift.png");
            gifts[2] = ImageLoader.load("greengift.png");
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Не могат да се заредят PNG файловете от папка assets.",
                    exception
            );
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g.drawImage(background, 0, 0, GameModel.WIDTH, GameModel.HEIGHT, null);
        drawItems(g);
        drawPlayer(g);
        drawEffects(g);
        drawHud(g);

        if (model.getLevelMessage() != null && !model.isGameOver()) {
            drawLevelBanner(g, model.getLevelMessage());
        }

        if (model.isGameOver()) {
            drawGameOver(g);
        }

        g.dispose();
    }

    private void drawPlayer(Graphics2D g) {
        Player player = model.getPlayer();
        int x = player.getX();
        int y = player.getY();
        int w = player.getWidth();
        int h = player.getHeight();

        if (!player.isFacingRight()) {
            g.drawImage(santa, x, y, w, h, null);
        } else {

            g.drawImage(santa, x + w, y, -w, h, null);
        }
    }

    private void drawItems(Graphics2D g) {
        for (FallingItem item : model.getItems()) {
            BufferedImage image;
            if (item.getType() == ItemType.COAL) {
                image = coal;
            } else {
                int idx = Math.floorMod(item.getAppearanceIndex(), gifts.length);
                image = gifts[idx];
            }
            g.drawImage(image, item.getX(), item.getY(), item.getSize(), item.getSize(), null);
        }
    }

    private void drawEffects(Graphics2D g) {
        for (GameModel.PickupEffect effect : model.getEffects()) {
            double p = effect.getProgress();
            int alpha = (int) Math.max(0, Math.min(255, (1.0 - p) * 255));
            int radius = (int) (12 + p * 28);

            boolean isGift = effect.getType() == ItemType.GIFT;
            Color baseColor = isGift ? new Color(80, 255, 140, alpha) : new Color(255, 70, 70, alpha);

            g.setColor(baseColor);
            g.drawOval(effect.getX() - radius / 2, effect.getY() - radius / 2, radius, radius);

            g.setFont(new Font("Arial", Font.BOLD, 22));
            String text = isGift ? "+1" : "-1 ♥";
            g.drawString(text, effect.getX() - 18, effect.getY() - (int) (p * 18));
        }
    }

    private void drawHud(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("Точки: " + model.getScore(), 20, 32);
        g.drawString("Животи: " + model.getLives(), 20, 62);
        g.drawString("Ниво: " + model.getLevel(), 20, 92);
        g.drawString(
                "Цел: " + model.getGiftsInLevel() + " / " + model.getLevelGoal(),
                20,
                122
        );

    }

    private void drawLevelBanner(Graphics2D g, String message) {
        g.setColor(new Color(0, 0, 0, 165));
        g.fillRoundRect(140, 210, GameModel.WIDTH - 280, 80, 20, 20);

        g.setColor(new Color(255, 235, 130));
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString(message, 195, 260);
    }
    private void drawGameOver(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, GameModel.WIDTH, GameModel.HEIGHT);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Край на играта", 230, 270);

        g.setFont(new Font("Arial", Font.BOLD, 26));
        g.drawString("Краен резултат: " + model.getScore(), 275, 325);
        g.drawString("Натисни R за нова игра", 245, 375);
    }

}