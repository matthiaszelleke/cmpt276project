package com.sfu.group4.Entity.stationary;
import com.sfu.group4.main.GamePanel;

/**
 * Represents a bonus reward in the game that is available only for a limited time.
 * This class extends {@link Reward} to utilize its structure while introducing
 * timing elements for spawn and de-spawn actions.
 */
public class BonusReward extends Reward{

    /**
     * The timestamp for when the reward is spawned in the game world.
     */
    double spawnTime = 0;

    /**
     * The timestamp for when the reward will de-spawn and no longer be available for collection.
     */
    double despawnTime = 0;

    /**
     * Constructs a new BonusReward instance with specified position, image, spawn time, and despawn time.
     *
     * @param gp The {@link GamePanel} instance.
     * @param worldX The x-coordinate of the bonus reward's position in the game world.
     * @param worldY worldY The y-coordinate of the bonus reward's position in the game world.
     * @param imagePath The path to the image file for the bonus reward's visual representation.
     * @param spawnTime The timestamp when the bonus reward appears in the game.
     * @param despawnTime The timestamp when the bonus reward disappears from the game.
     */
    public BonusReward(GamePanel gp, int worldX, int worldY, String imagePath, double spawnTime, double despawnTime){
        super(gp, worldX, worldY, imagePath);
        this.spawnTime = spawnTime;
        this.despawnTime = despawnTime;
    }

    /**
     * Sets the spawn time of the bonus reward.
     *
     * @param spawnTime The new spawn time.
     */
    public void setSpawntime(double spawnTime){
        this.spawnTime = spawnTime;
    }

    /**
     * Gets the spawn time of the bonus reward.
     *
     * @return The spawn time.
     */
    public double getSpawntime(){
        return this.spawnTime;
    }

    /**
     * Sets the de-spawn time of the bonus reward.
     *
     * @param despawnTime The new de-spawn time.
     */
    public void setDespawntime(double despawnTime){
        this.despawnTime = despawnTime;
    }

    /**
     * Gets the despawn time of the bonus reward.
     * @return The despawn time.
     */
    public double getDespawntime(){
        return this.despawnTime;
    }

    /**
     * Determines whether the bonus reward is currently spawned based on the current time.
     *
     * @param currentTime The current game time.
     * @return {@code true} if the bonus reward is within its spawn and despawn time, {@code false} otherwise.
     */
    public boolean isSpawned(double currentTime){
        //returns true if the reward is with the range of despawn time
        return currentTime > this.spawnTime && currentTime < this.despawnTime;
    }
}
