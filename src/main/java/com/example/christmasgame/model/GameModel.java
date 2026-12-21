package com.example.christmasgame.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameModel {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;
    public static final int PLAYER_SIZE = 80;
    public static final int ITEM_SIZE = 40;

    private final Random random = new Random();
    private final Player player = new Player(
            (WIDTH - PLAYER_SIZE) / 2,
            HEIGHT - PLAYER_SIZE - 25,
            PLAYER_SIZE,
            PLAYER_SIZE
    );
    private final List<FallingItem> items = new ArrayList<>();
    private final List<PickupEffect> effects = new ArrayList<>();
    private int score;
    private int lives;
    private int level;
    private int giftsInLevel;
    private int levelGoal;
    private String levelMessage;
    private int levelMessageTicks;
    private boolean gameOver;

    public GameModel() { reset();

    }

    public void reset() {
        items.clear();
        effects.clear();
        player.setX((WIDTH - PLAYER_SIZE) / 2);
        score = 0;
        lives = 3;
        level = 1;
        giftsInLevel = 0;
        levelGoal = 10;
        levelMessage = null;
        levelMessageTicks = 0;
        gameOver = false;

    }

    public void update(boolean moveLeft, boolean moveRight) {
        updateEffects();
        if (levelMessageTicks > 0) {
            levelMessageTicks--;
        }
        if (gameOver) {
            return;
        }

        if (moveLeft) player.move(-7, WIDTH);
        if (moveRight) player.move(7, WIDTH);
        spawnItems();

        for (int i = items.size() - 1; i >= 0; i--) {
            FallingItem item = items.get(i);
            item.update();

            if (item.getBounds().intersects(player.getBounds())) {
                int effectX = item.getX() + item.getSize() / 2;
                int effectY = item.getY() + item.getSize() / 2;
                effects.add(new PickupEffect(effectX, effectY, item.getType()));

                if (item.getType() == ItemType.GIFT) {
                    score++;
                    giftsInLevel++;
                    if (giftsInLevel >= levelGoal) {
                        level++;
                        giftsInLevel = 0;
                        levelGoal = level * 10;
                        levelMessage = "Преминаваш към ниво " + level + "!";
                        levelMessageTicks = 110;
                    }
                } else {
                    lives--;
                }

                items.remove(i);
                if (lives <= 0) gameOver = true;
            } else if (item.getY() > HEIGHT) {
                items.remove(i);
            }
        }
    }

    private void updateEffects() {
        for (int i = effects.size() - 1; i >= 0; i--) {
            PickupEffect effect = effects.get(i);
            effect.update();
            if (effect.isFinished()) effects.remove(i);
        }
    }

    private void spawnItems() {
        if (random.nextInt(35) == 0) {
            items.add(new FallingItem(
                    random.nextInt(WIDTH - ITEM_SIZE), -ITEM_SIZE, ITEM_SIZE, 4,
                    ItemType.GIFT, random.nextInt(3)
            ));
        }
        if (random.nextInt(100) == 0) {
            items.add(new FallingItem(
                    random.nextInt(WIDTH - ITEM_SIZE), -ITEM_SIZE, ITEM_SIZE, 5,
                    ItemType.COAL, 0
            ));
        }
    }

    public Player getPlayer() { return player; }
    public List<FallingItem> getItems() { return List.copyOf(items); }
    public List<PickupEffect> getEffects() { return List.copyOf(effects); }
    public int getScore() { return score; }
    public int getLives() { return lives; }
    public int getLevel() { return level; }
    public int getGiftsInLevel() { return giftsInLevel; }
    public int getLevelGoal() { return levelGoal; }
    public boolean isGameOver() { return gameOver; }
    public String getLevelMessage() { return levelMessageTicks > 0 ? levelMessage : null; }

    public static class PickupEffect {
        private int x;
        private int y;
        private final ItemType type;
        private int frame;
        private static final int DURATION = 35;

        public PickupEffect(int x, int y, ItemType type) {
            this.x = x;
            this.y = y;
            this.type = type;
        }

        public void update() {
            frame++;
            y--;
        }

        public boolean isFinished() { return frame >= DURATION; }
        public double getProgress() { return frame / (double) DURATION; }
        public int getX() { return x; }
        public int getY() { return y; }
        public ItemType getType() { return type; }
    }
}
