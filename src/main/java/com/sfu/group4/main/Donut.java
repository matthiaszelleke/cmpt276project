package com.sfu.group4.main;

public class Donut extends BonusReward {
    private String secondaryColor;
    public Donut() {
        super("light brown", 10, 5);
        secondaryColor = "pink";
    }
    
    public String getColor() {
        return super.getColor() + " and " + secondaryColor;
    }

    public void collect() {
        super.collect();
    }
}
