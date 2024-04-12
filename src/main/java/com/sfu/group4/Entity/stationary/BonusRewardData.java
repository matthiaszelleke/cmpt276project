package com.sfu.group4.Entity.stationary;

/**
 * Class that stores the data for the bonus rewards in the game.
 * @param spawnTime = time when the reward spawns
 * @param despawnTime = time when the reward despawns
 */
public class BonusRewardData extends RewardData{
    private double spawnTime, despawnTime;

    /**
     * Constructs a new BonusRewardData instance with specified position, spawn time, and despawn time.
     *
     * @param WorldX The x-coordinate of the bonus reward's position in the game world.
     * @param WorldY The y-coordinate of the bonus reward's position in the game world.
     * @param spawnTime The timestamp when the bonus reward appears in the game.
     * @param despawnTime The timestamp when the bonus reward disappears from the game.
     */
    public BonusRewardData(int WorldX, int WorldY, double spawnTime, double despawnTime) {
        super(WorldX, WorldY);
        this.spawnTime = spawnTime;
        this.despawnTime = despawnTime;
    }
    
    /**
     * Gets the x-coordinate of the bonus reward's position in the game world.
     *
     * @return The x-coordinate.
     */
    public int getWorldX() {
        return super.getWorldX();
    }

    /**
     * Gets the y-coordinate of the bonus reward's position in the game world.
     *
     * @return The y-coordinate.
     */
    public int getWorldY() {
        return super.getWorldY();
    }

    /**
     * Gets the spawn time of the bonus reward.
     *
     * @return The spawn time.
     */
    public double getSpawnTime() {
        return spawnTime;
    }
    
    /**
     * Gets the despawn time of the bonus reward.
     *
     * @return The despawn time.
     */
    public double getDespawnTime() {
        return despawnTime;
    }
    
}