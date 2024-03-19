package com.sfu.group4.Entity.stationary;
import com.sfu.group4.main.GamePanel;

/**
 * Represents a gold coin (regular) reward in the game. Collecting a gold coin increases
 * the player's score. This class extends {@link Reward}.
 */
public class GoldCoin extends Reward{

    /**
     * Constructs a new GoldCoin instance with a specified position in the game world.
     * Initializes the gold coin with its image and score value.
     *
     * @param gp The {@link GamePanel} instance for accessing game utilities and state.
     * @param worldX The x-coordinate of the gold coin's position in the game world.
     * @param worldY The y-coordinate of the gold coin's position in the game world.
     */
    public GoldCoin(GamePanel gp, int worldX, int worldY){
        super(gp, worldX, worldY, "src/main/java/resources/rewards/gold_coin.png");
        //Set the score value for collecting a gold coin.
        this.setScore(100);
    }

}