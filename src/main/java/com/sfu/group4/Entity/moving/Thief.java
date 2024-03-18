package com.sfu.group4.Entity.moving;

import java.util.Collections;
import java.util.List;
import java.util.Arrays;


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
        setDefaultValues();

        //get image for the thief
        getThiefImage();
    }
    @Override
    public void setDefaultValues() {
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;
    }

    //using one single image for now
    public void getThiefImage(){
        try{
            up1 = ImageIO.read(new File("src/main/java/res/thief/up1.png"));
            up2 = ImageIO.read(new File("src/main/java/res/thief/up2.png"));
            down1 = ImageIO.read(new File("src/main/java/res/thief/down1.png"));
            down2 = ImageIO.read(new File("src/main/java/res/thief/down2.png"));
            left1 = ImageIO.read(new File("src/main/java/res/thief/left1.png"));
            left2 = ImageIO.read(new File("src/main/java/res/thief/left2.png"));
            right1 = ImageIO.read(new File("src/main/java/res/thief/right1.png"));
            right2 = ImageIO.read(new File("src/main/java/res/thief/right2.png"));
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2){
        BufferedImage image = null;

        switch (this.direction) {
            case UP:
                if (spriteNum == 1) {
                    image = up1;
                }
                if (spriteNum == 2) {
                    image = up2;
                }
                break;
            case LEFT:
                if (spriteNum == 1) {
                    image = left1;
                }
                if (spriteNum == 2) {
                    image = left2;
                }
                break;
            case RIGHT:
                if (spriteNum == 1) {
                    image = right1;
                }
                if (spriteNum == 2) {
                    image = right2;
                }
                break;
            case DOWN:
                if (spriteNum == 1) {
                    image = down1;
                }
                if (spriteNum == 2) {
                    image = down2;
                }
                break;
        }

        // Calculate thief's position on the screen relative to the player
        this.screenX = this.WorldPosX - player.WorldPosX + this.player.screenX;
        this.screenY = this.WorldPosY - player.WorldPosY + this.player.screenY;
        g2.drawImage(image, this.screenX, this.screenY, gp.tileSize, gp.tileSize, null);
    }

    public void update() {
        Direction newDirection = null;

        if ((System.currentTimeMillis() - time_since_last_direction_change) > interval_between_direction_change) {
            newDirection = calculateNewDirectionTowardsPlayer();
            time_since_last_direction_change = System.currentTimeMillis();
        } else {
            newDirection = this.direction;
        }

        if (newDirection != null) {
            int originalX = this.WorldPosX;
            int originalY = this.WorldPosY;
            applyDirectionToPosition(newDirection);

            spriteCount++;
            if(spriteCount > 12){
                if(spriteNum == 1){
                    spriteNum = 2;
                }
                else if(spriteNum == 2){
                    spriteNum = 1;
                }
                spriteCount = 0;
            }
            gp.ck.checkTile(this);

            if(collisionOn) {
                // Attempt to find an alternative direction that does not result in collision
                Direction alternativeDirection = findAlternativeDirection();
                if (alternativeDirection != null) {
                    // Apply the alternative direction if found
                    applyDirectionToPosition(alternativeDirection);
                    gp.ck.checkTile(this);
                    if(collisionOn) {
                        // Revert to original position if still colliding
                        this.WorldPosX = originalX;
                        this.WorldPosY = originalY;
                    }
                } else {
                    // Revert to original position if no alternative direction found
                    this.WorldPosX = originalX;
                    this.WorldPosY = originalY;
                }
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
    private Direction findAlternativeDirection() {
        // Convert the array of directions to a list for easy manipulation
        List<Direction> directions = Arrays.asList(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT);

        // Shuffle the list to randomize the order of directions
        Collections.shuffle(directions);

        for (Direction possibleDirection : directions) {
            // Check if this direction is different from the current one
            if (possibleDirection != this.direction) {
                int tempX = this.WorldPosX;
                int tempY = this.WorldPosY;
                // Temporarily apply this direction
                applyDirectionToPosition(possibleDirection);
                gp.ck.checkTile(this);
                // Revert position after check
                this.WorldPosX = tempX;
                this.WorldPosY = tempY;
                // If no collision, this direction is a viable alternative
                if (!collisionOn) {
                    return possibleDirection;
                }
            }
        }
        // Return null if no alternative direction is found
        return null;
    }

    public void setPosition(int startX, int startY){
        this.WorldPosX = startX;
        this.WorldPosY = startY;
    }


}
