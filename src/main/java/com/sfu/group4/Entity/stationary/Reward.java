package com.sfu.group4.Entity.stationary;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.main.GamePanel;

import java.awt.*;
import java.io.IOException;


/**
 * Represents a reward item. This class encapsulates the properties
 * and behavior of rewards that players can collect to gain points.
 */
public class Reward extends Entity {

    /**
     * Flag indicating whether the reward has been collected by the player.
     */
    boolean isCollected = false;

    /**
     * Path to the image file used to display the reward in the game.
     */
    String imagePath;

    /**
     * The score value of the reward, indicating how many points the player gains upon collection.
     */
    private int score;

    /**
     * Constructs a new Reward instance with specified position and image.
     *
     * @param gp The GamePanel instance.
     * @param worldX The x-coordinate of the reward's position.
     * @param worldY The y-coordinate of the reward's position.
     * @param imagePath The path to the image file for the reward's visual representation.
     */
    public Reward(GamePanel gp, RewardData rewardData, String imagePath){
        super(gp);
        setWorldPosY(rewardData.getWorldY());
        setWorldPosX(rewardData.getWorldX());
        this.imagePath = imagePath;
        setDefaultValues();
    }

    /**
     * Sets the default values for the Reward's attributes, including the collision area and loading the image.
     */
    @Override
    public void setDefaultValues() {
        solidArea = new Rectangle(0, 0, gp.tileSize, gp.tileSize);

        try {
            up1 = this.imageLoader.loadImage(imagePath);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * Draws the reward on the game panel if it is within the visible area of the game world.
     *
     * @param g2 The {@link Graphics2D} object used for drawing the entity.
     */
    @Override
    public void draw(Graphics2D g2) {
        int screenX = this.getWorldPosX() - gp.getPlayer().getWorldPosX() + gp.getPlayer().getScreenX();
        int screenY = this.getWorldPosY() - gp.getPlayer().getWorldPosY() + gp.getPlayer().getScreenY();

        if(screenX + gp.tileSize > 0 && screenY + gp.tileSize > 0 &&
                screenX < gp.screenWidth && screenY < gp.screenHeight) {
            g2.drawImage(up1, screenX, screenY, gp.tileSize, gp.tileSize, null);
        }
    }

    /**
     * Returns whether the reward has been collected by the player.
     *
     * @return true if the reward has been collected, false otherwise.
     */
    public boolean isCollected() {
        return isCollected;
    }

    /**
     * Sets the collected status of the reward.
     * @param isCollected true to mark the reward as collected, false otherwise.
     */
    public void setCollected(boolean isCollected) {
        this.isCollected = isCollected;
    }

    /**
     * Gets the score value of the reward.
     *
     * @return The score value of the reward.
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score value of the reward.
     *
     * @param score The score value to be set for this.
     */
    public void setScore(int score){
        this.score = score;
    }
}