package com.sfu.group4.Entity.stationary;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;

/**
 * Represents a punishment object in the game that players should avoid.
 * Encapsulates the concept of a game entity that applies a penalty to the player
 * upon interaction, such as stepping on a puddle or pit hole.
 * <p>
 * This class extends the {@link Entity} class,
 * utilizing its structure while adding specific behaviors like penalties.
 * </p>
 */
public class Punishment extends Entity {

    /**
     * Indicates whether the punishment has been applied to the player.
     */
    boolean punishmentApplied;

    /**
     * Path to the image file used as the graphical representation of the punishment.
     */
    String imagePath;

    /**
     * The penalty amount that this punishment applies to the player's score.
     */
    private int penalty;

    /**
     * Constructs a Punishment instance with specified position and image.
     *
     * @param gp The GamePanel class instance.
     * @param worldX The x-coordinate of the punishment's position in the game world.
     * @param worldY The y-coordinate of the punishment's position in the game world.
     * @param imagePath The path to the image file for the punishment's visual representation.
     */
    public Punishment(GamePanel gp, int worldX, int worldY, String imagePath){
        this.gp = gp;
        this.WorldPosX = worldX;
        this.WorldPosY = worldY;
        this.imagePath = imagePath;
        setDefaultValues();
    }

    /**
     * Sets the default values for the Punishment's attributes, including the collision area
     * and loading the image.
     */
    @Override
    public void setDefaultValues() {
        solidArea = new Rectangle(0, 0, gp.tileSize, gp.tileSize);

        try {
            up1 = ImageIO.read(this.getClass().getResource(imagePath));
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * Draws the punishment on the game panel if it is within the visible area of the game world.
     *
     * @param g2 The {@link Graphics2D} object used for drawing the entity.
     */
    @Override
    public void draw(Graphics2D g2) {
        int screenX = this.WorldPosX - gp.player.WorldPosX + gp.player.screenX;
        int screenY = this.WorldPosY - gp.player.WorldPosY + gp.player.screenY;

        if(screenX + gp.tileSize > 0 && screenY + gp.tileSize > 0 &&
                screenX < gp.screenWidth && screenY < gp.screenHeight) {
            g2.drawImage(up1, screenX, screenY, gp.tileSize, gp.tileSize, null);
        }
    }

    /**
     * Returns whether the punishment has already been applied to the player.
     *
     * @return true if the punishment has been applied, false otherwise.
     */
    public boolean isPunishmentApplied() {
        return punishmentApplied;
    }

    /**
     * Sets the punishment applied status.
     *
     * @param punishmentApplied true to mark the punishment as applied, false otherwise.
     */
    public void setPunishmentApplied(boolean punishmentApplied) {
        this.punishmentApplied = punishmentApplied;
    }

    /**
     * Returns the penalty amount associated with this punishment.
     *
     * @return The penalty amount.
     */
    public int getPenalty(){
        return this.penalty;
    }

    /**
     * Sets the penalty amount for this punishment.
     *
     * @param penalty The penalty amount to set.
     */
    public void setPenalty(int penalty) {
        this.penalty = penalty;
    }
}
