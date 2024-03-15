package com.sfu.group4.Entity.moving;


import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.Entity.Direction;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.KeyHandler;


public class Player extends Entity{

    //for game usage
    GamePanel gp;
    KeyHandler keyH;


    public final int screenX;
    public final int screenY;

    public int score;

    public Player(GamePanel gp, KeyHandler keyH){
        //setup player
        this.gp = gp;
        this.keyH = keyH;

        this.score = 0; //initialize score is 0

        solidArea = new Rectangle();
        solidArea.x = 9;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;
        
        screenX = gp.screenWidth/2 - gp.tileSize/2;
        screenY = gp.screenHeight/2 - gp.tileSize/2;


        setDefaultValues(); //set player position, speed, direction
        getPlayerImage(); //load player image, currently the default is a single image for all direaction of the player 
    }

    public void setDefaultValues(){

        //set player default position
        // at tile (2,2) on world map (near top left corner)
        WorldPosX = 90;
        WorldPosY = 80;

        speed = 4; //set player moving speed
        this.direction = Direction.DOWN; //set player default direction

    
    }

    public void update(){

        //keyboard input
        // W A S D for movement
        if(keyH.upPressed == true || keyH.downPressed == true  || keyH.leftPressed == true  || keyH.rightPressed == true ){
            if(keyH.upPressed == true){
                this.direction = Direction.UP;
            }
            else if(keyH.downPressed == true){
                this.direction = Direction.DOWN;
            }
            else if(keyH.leftPressed == true){
                this.direction = Direction.LEFT;
            }
            else if(keyH.rightPressed == true){
                this.direction = Direction.RIGHT;
            }
    
        //check collision for the player
        //if hit the wall, stop moving
        collisionOn = false;
        gp.ck.checkTile(this);

        //if not hit the wall, keep moving
        if(collisionOn == false){
            switch(this.direction){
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
       switch(this.direction){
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

    public boolean checkCollisionWith(Entity entity) {
        // Simple collision detection based on position overlap
        Rectangle playerRect = new Rectangle(this.WorldPosX, this.WorldPosY, this.solidArea.width, this.solidArea.height);
        Rectangle entityRect = new Rectangle(entity.WorldPosX, entity.WorldPosY, entity.solidArea.width, entity.solidArea.height);
        // Check if the rectangles overlap
        return playerRect.intersects(entityRect);
    }
}
