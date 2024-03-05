package com.sfu.group4.Entity;


import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.KeyHandler;


public class Player extends Entity{
    GamePanel gp;
    KeyHandler keyH;

    public Player(GamePanel gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;

        setDefaultValues();
    }

    public void setDefaultValues(){
        posX = 100;
        posY = 100;
        speed = 4;
        direction = "down";
        getPlayerImage();
        
    }

    public void update(){
        if(keyH.upPressed == true){
            direction = "up";
            posY -= speed;
        }
        else if(keyH.downPressed == true){
            direction = "down";
            posY += speed;
        }
        else if(keyH.leftPressed == true){
            direction = "left";
            posX -= speed;
        }
        else if(keyH.rightPressed == true){
            direction = "right";
            posX += speed;
        }

    }

    public void draw(Graphics2D g2){
    
       BufferedImage image = null;
       switch(direction){
        case "up":
            image = up1;
            break;
        case "left":
            image = up1;
            break;
        case "right":
            image = up1;
            break;
        case "down":
            image = up1;
            break;
       }

       g2.drawImage(image,posX,posY,gp.tileSize,gp.tileSize,null);
    }

    public void getPlayerImage(){
        try{
            up1 = ImageIO.read(new File("src/main/java/res/player/New Piskel.png"));

        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
