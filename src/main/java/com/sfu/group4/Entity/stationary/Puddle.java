package com.sfu.group4.Entity.stationary;

import com.sfu.group4.main.GamePanel;

/**
 * Represents a puddle punishment in the game. Stepping into a puddle results
 * in a penalty to the player. This class extends {@link Punishment} to utilize
 * its structure while specifying the puddle-specific penalty and image.
 */
public class Puddle extends Punishment{

    /**
     * Constructs a new Puddle instance with a specified position in the game world.
     * Initializes the puddle with its image and penalty value.
     *
     * @param gp The {@link GamePanel} instance for accessing game utilities and state.
     * @param worldX The x-coordinate of the puddle's position in the game world.
     * @param worldY The y-coordinate of the puddle's position in the game world.
     */
    public Puddle(GamePanel gp, int worldX, int worldY){
        super(gp, worldX, worldY, "src/main/java/resources/puddle/Puddle.png");
        this.setPenalty(100);
    }
}
