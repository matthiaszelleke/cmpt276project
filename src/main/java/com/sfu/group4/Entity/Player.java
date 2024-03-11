package com.sfu.group4.Entity;


import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.KeyHandler;


public class Player extends Entity{
    GamePanel gp;
    KeyHandler keyH;

    public final int screenX;
    public final int screenY;

    public int score;

    public Player(GamePanel gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;
        this.score = 0;

        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;
        
        screenX = gp.screenWidth/2 - gp.tileSize/2;
        screenY = gp.screenHeight/2 - gp.tileSize/2;

        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues(){
        WorldPosX = 100;
        WorldPosY = 100;
        speed = 4;
        direction = "down";
      
        
    }

    public void update(){
        if(keyH.upPressed == true || keyH.downPressed == true  || keyH.leftPressed == true  || keyH.rightPressed == true ){
            if(keyH.upPressed == true){
                direction = "up";
            }
            else if(keyH.downPressed == true){
                direction = "down";
            }
            else if(keyH.leftPressed == true){
                direction = "left";
            }
            else if(keyH.rightPressed == true){
                direction = "right";   
            }
    

        collisionOn = false;
        gp.ck.checkTile(this);

    
        if(collisionOn == false){
            switch(direction){
                case "up":
                    WorldPosY -= speed;
                    break;
                case "left":
                    WorldPosX -= speed;
                    break;
                case "right":
                    WorldPosX += speed;
                    break;
                case "down":
                    WorldPosY += speed;
                    break;    
            }
        }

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

       g2.drawImage(image,screenX,screenY,gp.tileSize,gp.tileSize,null);
    }

    public void getPlayerImage(){
        try{
            up1 = ImageIO.read(new File("src/main/java/res/player/New Piskel.png"));

        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
