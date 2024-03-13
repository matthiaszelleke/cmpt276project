package com.sfu.group4.Entity.moving;


import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.Entity.direction;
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
        this.d = direction.DOWN;
        getPlayerImage();
        
    }

    public void update(){
        if(keyH.upPressed == true || keyH.downPressed == true  || keyH.leftPressed == true  || keyH.rightPressed == true ){
            if(keyH.upPressed == true){
                this.d = direction.UP;
            }
            else if(keyH.downPressed == true){
                this.d = direction.DOWN;
            }
            else if(keyH.leftPressed == true){
                this.d = direction.LEFT;
            }
            else if(keyH.rightPressed == true){
                this.d = direction.RIGHT;
            }
    

        collisionOn = false;
        gp.ck.checkTile(this);

    
        if(collisionOn == false){
            switch(this.d){
                case UP:
                    WorldPosY -= speed;
                    break;
                case LEFT:
                    WorldPosX -= speed;
                    break;
                case RIGHT:
                    WorldPosX += speed;
                    break;
                case DOWN:
                    WorldPosY += speed;
                    break;    
            }
        }

    }

    }

    public void draw(Graphics2D g2){
    
       BufferedImage image = null;
       switch(this.d){
        case UP:
            image = up1;
            break;
        case LEFT:
            image = up1;
            break;
        case RIGHT:
            image = up1;
            break;
        case DOWN:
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
