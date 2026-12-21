package com.example.christmasgame.model;

import java.awt.Rectangle;

public class Player {
    private int x;
    private final int y;
    private final int width;
    private final int height;
    private boolean facingRight = true;

    public Player(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void move(int amount, int screenWidth) {
        if (amount < 0) {
            facingRight = false;
        } else if (amount > 0) {
            facingRight = true;
        }
        x += amount;
        x = Math.max(0, Math.min(x, screenWidth - width));
    }

    public Rectangle getBounds() {
        return new Rectangle(x + 8, y + 8, width - 16, height - 12);
    }
    public void setX(int x) {
        this.x = x;
    }


    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public boolean isFacingRight() { return facingRight; }
}
