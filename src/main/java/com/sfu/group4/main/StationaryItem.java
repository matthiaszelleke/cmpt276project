package com.sfu.group4.main;
import java.io.File;
import java.awt.Graphics2D;

public abstract class StationaryItem {
    private File image_dir;
    private int posX;
    private int posY;
    private int value = 0;
    private boolean isCollected = false;

    

    public StationaryItem(File image_dir, int value) {
        this.image_dir = image_dir;
        this.value = value;
        this.posX = 5;
        this.posY = 5;
    }

    
    public int getValue() {
        return value;
    }

    public void collect() {
        isCollected = true;
    }

    public void draw(Graphics2D g2) {


        g2.drawImage(image_dir, posX, posY, null);
        

    }
}
