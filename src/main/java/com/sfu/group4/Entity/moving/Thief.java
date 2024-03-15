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
public class Thief extends Entity{

    //for game usage
    GamePanel gp;
    Player player;

    public  int screenX;
    public  int screenY;
    public  long interval_between_direction_change; //in milliseconds
    public  long time_since_last_direction_change;  //in milliseconds

    //constructor
    public Thief(GamePanel gp, Player player, int startX, int startY, int speed){
        //setup thief
        this.gp = gp;
        this.player = player;
        this.interval_between_direction_change = 1000;
        this.time_since_last_direction_change = 0;


        this.WorldPosX = startX;
        this.WorldPosY = startY;
        this.direction = Direction.DOWN;//default initial Direction
        this.speed = speed;

        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;

        //get image for the thief
        getThiefImage();
    }

    //using one single image for now
    public void getThiefImage(){
        try{
            up1 = ImageIO.read(new File("src/main/java/res/thief/thief.png"));
            down1 = up1;
            left1 = up1;
            right1 = up1;
        }catch(IOException e){
            e.printStackTrace();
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

        // Calculate thief's position on the screen relative to the player
        this.screenX = this.WorldPosX - player.WorldPosX + this.player.screenX;
        this.screenY = this.WorldPosY - player.WorldPosY + this.player.screenY;
        g2.drawImage(image, this.screenX, this.screenY, gp.tileSize, gp.tileSize, null);
    }

    public void update(){

        Direction newDirection = null;
        //calculate the thief new direction
        //if current time - time since last direction change > interval_between_direction_change
        if ((System.currentTimeMillis() - time_since_last_direction_change) > interval_between_direction_change){
            newDirection = calculateNewDirectionTowardsPlayer();
            time_since_last_direction_change = System.currentTimeMillis();
        }

        else{
            newDirection = this.direction;
        }



        if (newDirection!=null){
            int originalX = this.WorldPosX;
            int originalY = this.WorldPosY;
            applyDirectionToPosition(newDirection);
            //check that it is not colliding with any walls
            gp.ck.checkTile(this);
            //if collides;
            if(collisionOn){
                //revertPosition
                this.WorldPosX = originalX;
                this.WorldPosY = originalY;
                collisionOn = false;
            }
        }

        

    }

    private Direction calculateNewDirectionTowardsPlayer(){

        int dx = player.WorldPosX - this.WorldPosX;
        int dy = player.WorldPosY - this.WorldPosY;

        //decide bw right and left direction
        Direction horizontalDirection = dx > 0 ? Direction.RIGHT : Direction.LEFT;

        //decide bw up and down direction
        Direction verticalDirection = dy > 0 ? Direction.DOWN : Direction.UP;

        //if horizontal difference is greater than vertical - move horizontally left or right
        if(Math.abs(dx) > Math.abs(dy)){
            return horizontalDirection;
        }
        else{
            return verticalDirection;
        }
    }

    private void applyDirectionToPosition(Direction d){
        this.direction = d;
        switch(d){
            case UP:
                this.WorldPosY -= this.speed;
                break;
            case DOWN:
                this.WorldPosY += this.speed;
                break;
            case LEFT:
                this.WorldPosX -= this.speed;
                break;
            case RIGHT:
                this.WorldPosX += this.speed;
                break;
        }

    }
    public boolean checkPlayerThiefCollision() {
        // Simple collision detection based on position overlap
        Rectangle playerRect = new Rectangle(player.WorldPosX, player.WorldPosY, player.solidArea.width, player.solidArea.height);
        Rectangle thiefRect = new Rectangle(this.WorldPosX, this.WorldPosY, this.solidArea.width, this.solidArea.height);

        // Check if the rectangles overlap
        return playerRect.intersects(thiefRect);
    }
}
