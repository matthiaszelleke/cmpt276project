package com.sfu.group4.main;

public abstract class StationaryItem {
    private String color;
    private int value = 0;
    private boolean isCollected = false;

    

    public StationaryItem(String color, int value) {
        this.color = color;
        this.value = value;
    }

    public String getColor() {
        return color;
    }

    public int getValue() {
        return value;
    }

    public void collect() {
        isCollected = true;
    }
}
