package com.sfu.group4.Entity.stationary;

import com.sfu.group4.main.GamePanel;

/**
 * Represents a pithole punishment in the game. Falling into a pithole results
 * in a larger penalty to the player compared to puddle (another punishment type). This class extends
 * {@link Punishment}.
 */
public class Pithole extends Punishment{

    /**
     * Constructs a new Pithole instance with a specified position in the game world.
     * Initializes the pithole with its image and a higher penalty value.
     *
     * @param gp The {@link GamePanel} instance for accessing game utilities and state.
     * @param worldX The x-coordinate of the pithole's position in the game world.
     * @param worldY The y-coordinate of the pithole's position in the game world.
     */

    public Pithole(GamePanel gp, int worldX, int worldY){
        super(gp, worldX, worldY, "src/main/java/resources/pithole/Pithole.png");
        // Set the specific penalty for falling into a pithole.
        this.setPenalty(200);
    }
}
