package com.example.christmasgame.model;

import java.awt.Rectangle;

public class FallingItem {
    private int x;
    private int y;
    private final int size;
    private final int speed;
    private final ItemType type;
    private final int appearanceIndex;

    public FallingItem(int x, int y, int size, int speed, ItemType type, int appearanceIndex) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
        this.type = type;
        this.appearanceIndex = appearanceIndex;
    }

    public void update() { y += speed; }

    public Rectangle getBounds() {
        return new Rectangle(x + 3, y + 3, size - 6, size - 6);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getSize() { return size; }
    public ItemType getType() { return type; }
    public int getAppearanceIndex() { return appearanceIndex; }
}
