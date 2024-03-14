package com.sfu.group4.Entity.stationary;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.main.GamePanel;

public class Puddle extends Entity {

    GamePanel gp;

    private boolean punishment_applied;

    public Puddle(GamePanel gp, int worldX, int worldY) {
        this.gp = gp;
        this.WorldPosX = worldX;
        this.WorldPosY = worldY;
        setDefaultValues();
    }


    @Override
    public void setDefaultValues() {
        solidArea = new Rectangle(0, 0, gp.tileSize, gp.tileSize);

        try {
            up1 = ImageIO.read(new File("src/main/java/res/puddle/Puddle.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {
        // Puddles are static
    }

    @Override
    public void draw(Graphics2D g2) {
        // Convert world position to screen position
        int screenX = this.WorldPosX - gp.player.WorldPosX + gp.player.screenX;
        int screenY = this.WorldPosY - gp.player.WorldPosY + gp.player.screenY;

        // Check if the puddle is within the visible screen area before drawing
        if(screenX + gp.tileSize > 0 && screenY + gp.tileSize > 0 &&
                screenX < gp.screenWidth && screenY < gp.screenHeight) {
            g2.drawImage(up1, screenX, screenY, gp.tileSize, gp.tileSize, null);
        }
    }

    public boolean isPunishment_applied(){
        return punishment_applied;
    }

    public void setPunishment_applied(boolean flag){
        punishment_applied = flag;
    }
}