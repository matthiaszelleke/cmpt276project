package com.sfu.group4.Entity.stationary;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Reward extends Entity {
    GamePanel gp;
    boolean isCollected = false;
    String imagePath;
    private int score;

    public Reward(GamePanel gp, int worldX, int worldY, String imagePath){
        this.gp = gp;
        this.WorldPosX = worldX;
        this.WorldPosY = worldY;
        this.imagePath = imagePath;
        this.score = 100;
        setDefaultValues();
    }

    @Override
    public void setDefaultValues() {
        solidArea = new Rectangle(0, 0, gp.tileSize, gp.tileSize);

        try {
            up1 = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            e.printStackTrace();
        }

    }


    @Override
    public void draw(Graphics2D g2) {
        int screenX = this.WorldPosX - gp.player.WorldPosX + gp.player.screenX;
        int screenY = this.WorldPosY - gp.player.WorldPosY + gp.player.screenY;

        if(screenX + gp.tileSize > 0 && screenY + gp.tileSize > 0 &&
                screenX < gp.screenWidth && screenY < gp.screenHeight) {
            g2.drawImage(up1, screenX, screenY, gp.tileSize, gp.tileSize, null);
        }
    }

    public boolean isCollected() {
        return isCollected;
    }
    
    public void setCollected(boolean isCollected) {
        this.isCollected = isCollected;
    }

    public int getScore() {
        return score;
    }
}