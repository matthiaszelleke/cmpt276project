package com.sfu.group4.Entity.stationary;

/**
 * Class that stores the data for the rewards in the game.
 * @param WorldX = x-coordinate of the reward
 * @param WorldY = y-coordinate of the reward
 */
public class RewardData {
    private int WorldX, WorldY;

    /**
     * Constructs a new RewardData instance with specified position.
     *
     * @param WorldX The x-coordinate of the reward's position in the game world.
     * @param WorldY The y-coordinate of the reward's position in the game world.
     */
    public RewardData(int WorldX, int WorldY) {
        this.WorldX = WorldX;
        this.WorldY = WorldY;
    }
    
    /**
     * Gets the x-coordinate of the reward's position in the game world.
     * @return The x-coordinate.
     */
    public int getWorldX() {
        return WorldX;
    }

    /**
     * Gets the y-coordinate of the reward's position in the game world.
     * @return The y-coordinate.
     */
    public int getWorldY() {
        return WorldY;
    }
    
}
