package com.sfu.group4.Entity.moving;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Arrays;


import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.Entity.Direction;
import com.sfu.group4.Entity.stationary.Interacts;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.GameState;
import com.sfu.group4.main.Sound;

/**
 * Representing a thief(moving enemy)entity in the game.
 * The Thief moves closer to the player by changing direction periodically, aiming to challenge the player.
 * This class extends the Entity class, utilizing its basic entity structure while
 * adding specific behaviors like periodic direction change and collision handling.
 */
public class Thief extends Entity implements Interacts, Moves{

    private List<Thief> allThieves;

    /**
     * Reference to the Player entity to allow the Thief to respond to the player's position.
     */
    Player player;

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
    public Thief(GamePanel gp, Player player, List<Thief> allThieves, int startX, int startY, int speed){
        super(gp);
        this.allThieves = allThieves;
        allThieves.add(this);
        //setup thief
        this.gp = gp;
        this.player = player;
        this.interval_between_direction_change = 1000;
        this.time_since_last_direction_change = 0;


        setWorldPosY(startY);
        setWorldPosX(startX);
        this.direction = Direction.DOWN;//default initial Direction
        setSpeed(speed);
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
            up1 = this.imageLoader.loadImage("/thief/up1.png");
            up2 = this.imageLoader.loadImage("/thief/up2.png");
            down1 = this.imageLoader.loadImage("/thief/down1.png");
            down2 = this.imageLoader.loadImage("/thief/down2.png");
            left1 = this.imageLoader.loadImage("/thief/left1.png");
            left2 = this.imageLoader.loadImage("/thief/left2.png");
            right1 = this.imageLoader.loadImage("/thief/right1.png");
            right2 = this.imageLoader.loadImage("/thief/right2.png");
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
        /**
         * Screen X and Y coordinates for drawing the Thief relative to the player's position.
         */
        int screenX = this.getWorldPosX() - player.getWorldPosX() + this.player.getScreenX();
        int screenY = this.getWorldPosY() - player.getWorldPosY() + this.player.getScreenY();
        g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }

    /**
     * Updates the Thief's state, including handling direction changes and collision detection.
     */
    @Override
    public void positionUpdate() {
        Direction newDirection = null;

        if ((System.currentTimeMillis() - time_since_last_direction_change) > interval_between_direction_change) {
            newDirection = calculateNewDirectionTowardsPlayer();
            time_since_last_direction_change = System.currentTimeMillis();
        } else {
            newDirection = this.direction;
        }

        if (newDirection != null) {
            int originalX = this.getWorldPosX();
            int originalY = this.getWorldPosY();
            applyDirectionToPosition(newDirection);

            updateSpriteAnimation();

            gp.getCk().checkTile(this);

            if(isCollisionOn() || checkCollisionWithOtherThieves()) {
                // Attempt to find an alternative direction that does not result in collision
                Direction alternativeDirection = findAlternativeDirection();
                if (alternativeDirection != null) {
                    // Apply the alternative direction if found
                    applyDirectionToPosition(alternativeDirection);
                } else {
                    // Revert to original position if no alternative direction found
                    setWorldPosX(originalX);
                    setWorldPosY(originalY);
                }
                setCollisionOn(false);
            }
        }
    }

    /**
     * Calculates a new direction towards the player to simulate chasing behavior.
     *
     * @return The new direction calculated based on the player's position.
     */
    private Direction calculateNewDirectionTowardsPlayer(){

        int dx = player.getWorldPosX() - this.getWorldPosX();
        int dy = player.getWorldPosY() - this.getWorldPosY();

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
                setWorldPosY(getWorldPosY() - getSpeed());
                break;
            case DOWN:
                setWorldPosY(getWorldPosY() + getSpeed());
                break;
            case LEFT:
                setWorldPosX(getWorldPosX() - getSpeed());
                break;
            case RIGHT:
                setWorldPosX(getWorldPosX() + getSpeed());
                break;
        }

    }

    /**
     * Finds an alternative random direction to move when the current direction results in a collision.
     *
     * @return An alternative direction that doesn't lead to a collision, or null if no such direction exists.
     */
    public Direction findAlternativeDirection() {
        // Convert the array of directions to a list for easy manipulation
        List<Direction> directions = new ArrayList<>(Arrays.asList(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT));
        directions.remove(this.direction);

        // Shuffle the list to randomize the order of directions
        Collections.shuffle(directions);

        for (Direction possibleDirection : directions) {
            int originalX = getWorldPosX();
            int originalY = getWorldPosY();

            // Temporarily apply this direction
            applyDirectionToPosition(possibleDirection);
            // Check for collision
            gp.getCk().checkTile(this);

            // Revert to the original position
            setWorldPosX(originalX);
            setWorldPosY(originalY);

            // If no collision, this direction is a viable alternative
            if (!this.isCollisionOn() && !this.checkCollisionWithOtherThieves()) {
                return possibleDirection;
            }
        }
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
        setWorldPosX(startX);
        setWorldPosY(startY);
    }

    /**
     * Checks if the Thief collides with another Thief entity.
     * @return True if a collision is detected, false otherwise.
     */
    public boolean checkCollisionWithOtherThieves() {
        for (Thief otherThief : allThieves) {
            if (otherThief != this && checkCollisionWith(otherThief)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Interacts with the player entity, triggering a game over if the player collides with the Thief.
     *
     * @param player The player entity to interact with.
     * @param sound The sound object to play sound effects.
     */
    @Override
    public void interact(Player player, Sound sound) {
        if (player.checkCollisionWith(this)){
            sound.setFile(2); // For game over
            sound.play();
            this.gp.setCurrent_state(GameState.END_STATE);
            this.gp.setThiefCaughtPlayer(true);
            sound.setFile(0);
            sound.stop();
        }
    }
    /**
     * Checks if the Thief should interact with the player entity.
     *
     * @return True if the Thief should interact with the player, false otherwise.
     */
    public boolean shouldInteract(){
        return (gp.getPlayer().checkCollisionWith(this));
    }

}
