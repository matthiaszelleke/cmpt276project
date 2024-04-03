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

/**
 * Representing a thief(moving enemy)entity in the game.
 * The Thief moves closer to the player by changing direction periodically, aiming to challenge the player.
 * This class extends the Entity class, utilizing its basic entity structure while
 * adding specific behaviors like periodic direction change and collision handling.
 */
public class Thief extends Entity{

    private List<Thief> allThieves;

    /**
     * Reference to the Player entity to allow the Thief to respond to the player's position.
     */
    Player player;

    /**
     * Screen X and Y coordinates for drawing the Thief relative to the player's position.
     */
    public  int screenX;
    public  int screenY;

    /**
     * Interval between direction changes for the Thief, in milliseconds.
     */
    public  long interval_between_direction_change;

    /**
     * Tracks the time since the last direction change to manage periodic direction updates.
     */
    public  long time_since_last_direction_change;  //in milliseconds

    /**
     * Constructs a Thief entity with initial settings.
     *
     * @param gp The GamePanel instance for accessing game utilities and state.
     * @param player The Player instance for interacting with the player entity.
     * @param startX The initial X-coordinate of the Thief in the game world.
     * @param startY The initial Y-coordinate of the Thief in the game world.
     * @param speed The speed at which the Thief moves(slower than player).
     */
    public Thief(GamePanel gp, Player player, List<Thief> allThieves,int startX, int startY, int speed){
        this.allThieves = allThieves;
        allThieves.add(this);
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

    /**
     * Sets default values for the Thief's attributes, including its collision area.
     */
    @Override
    public void setDefaultValues() {
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;
    }

    /**
     * Loads the images for the Thief's sprite from the resource directory.
     */
    public void getThiefImage(){
        try{
            up1 = ImageIO.read(new File("src/main/java/resources/thief/up1.png"));
            up2 = ImageIO.read(new File("src/main/java/resources/thief/up2.png"));
            down1 = ImageIO.read(new File("src/main/java/resources/thief/down1.png"));
            down2 = ImageIO.read(new File("src/main/java/resources/thief/down2.png"));
            left1 = ImageIO.read(new File("src/main/java/resources/thief/left1.png"));
            left2 = ImageIO.read(new File("src/main/java/resources/thief/left2.png"));
            right1 = ImageIO.read(new File("src/main/java/resources/thief/right1.png"));
            right2 = ImageIO.read(new File("src/main/java/resources/thief/right2.png"));
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Draws the Thief on the screen, selecting the appropriate sprite based on the current direction.
     *
     * @param g2 The graphics context used for drawing.
     */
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

    /**
     * Updates the Thief's state, including handling direction changes and collision detection.
     */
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

            if(collisionOn || checkCollisionWithOtherThieves()) {
                // Attempt to find an alternative direction that does not result in collision
                Direction alternativeDirection = findAlternativeDirection();
                if (alternativeDirection != null) {
                    // Apply the alternative direction if found
                    applyDirectionToPosition(alternativeDirection);
                    gp.ck.checkTile(this);
                    if(collisionOn || checkCollisionWithOtherThieves()) {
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

    /**
     * Calculates a new direction towards the player to simulate chasing behavior.
     *
     * @return The new direction calculated based on the player's position.
     */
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

    /**
     * Applies the given direction to the Thief's position, updating its coordinates based on its speed.
     *
     * @param d The direction to apply.
     */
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

    /**
     * Finds an alternative random direction to move when the current direction results in a collision.
     *
     * @return An alternative direction that doesn't lead to a collision, or null if no such direction exists.
     */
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
    /**
     * Sets the Thief's position in the game world. This is specifically used to
     * instantiate thieves at correct position when playing again
     *
     * @param startX The new X-coordinate.
     * @param startY The new Y-coordinate.
     */
    public void setPosition(int startX, int startY){
        this.WorldPosX = startX;
        this.WorldPosY = startY;
    }

    private boolean checkCollisionWithOtherThieves() {
        for (Thief otherThief : allThieves) {
            if (otherThief != this && checkCollisionWith(otherThief)) {
                return true;
            }
        }
        return false;
    }

}
