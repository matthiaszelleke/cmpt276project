package com.sfu.group4.main;

public class BonusReward extends StationaryItem{
    private int duration;

    public BonusReward(String color, int value, int duration) {
        super(color, value);
        this.duration = duration;
    }

    public int getValue() {
        return super.getValue();
    }

    public String getColor() {
        return super.getColor();
    }
    
    public void collect() {
        super.collect();
    }


    
}