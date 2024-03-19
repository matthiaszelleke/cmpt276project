package com.sfu.group4.Entity.stationary;
import com.sfu.group4.main.GamePanel;

/**
 * Represents a diamond reward in the game, which is a type of bonus reward
 * that players can collect to gain a significant score boost.
 *
 * Diamonds have both spawn and despawn times, making them available only for a limited duration.
 * This class extends {@link BonusReward}.
 */
public class Diamond extends BonusReward{

    /**
     * Constructs a new Diamond instance with specified position, spawn time, and despawn time.
     * Initializes the diamond with a high score value and sets its unique image.
     *
     * @param gp The {@link GamePanel} instance for accessing game utilities and state.
     * @param worldX The x-coordinate of the diamond's position in the game world.
     * @param worldY The y-coordinate of the diamond's position in the game world.
     * @param spawnTime The timestamp when the diamond appears in the game.
     * @param despawnTime The timestamp when the diamond disappears from the game.
     */
    public Diamond(GamePanel gp, int worldX, int worldY, double spawnTime, double despawnTime){
        super(gp, worldX, worldY, "src/main/java/resources/rewards/diamond.png", spawnTime, despawnTime);
        // Set a high score value for collecting a diamond as compared to regular gold coins.
        this.setScore(500);
    } 
}