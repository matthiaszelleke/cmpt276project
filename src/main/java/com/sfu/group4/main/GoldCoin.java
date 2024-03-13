package com.sfu.group4.main;
import java.io.File;
import java.awt.Graphics2D;


public class GoldCoin extends StationaryItem{

    public GoldCoin() {
        super(new File("src/main/java/res/tiles/goldcoin.png"), 10);
    }
    
    public int getValue() {
        return super.getValue();
    }

    public void collect() {
        super.collect();
    }
    
    public void draw(Graphics2D g2) {

        
    }
}
