package com.sfu.group4.Entity.stationary;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.Entity.moving.*;
import com.sfu.group4.main.Sound;

/**
 * Represents a gold coin (regular) reward in the game. Collecting a gold coin increases
 * the player's score. This class extends {@link Reward}.
 */
public class GoldCoin extends Reward implements Interacts {

    /**
     * Constructs a new GoldCoin instance with a specified position in the game world.
     * Initializes the gold coin with its image and score value.
     *
     * @param gp The {@link GamePanel} instance for accessing game utilities and state.
     * @param worldX The x-coordinate of the gold coin's position in the game world.
     * @param worldY The y-coordinate of the gold coin's position in the game world.
     */
    public GoldCoin(GamePanel gp, RewardData data){
        super(gp, data, "/rewards/gold_coin.png");
        //Set the score value for collecting a gold coin.
        this.setScore(100);
    }
    /**
     * This method is called when the player interacts with the gold coin.
     */
    @Override
    public void interact(Player player, Sound sound) {
        if (!isCollected()) {
            player.setScore(player.getScore() + this.getScore());
            sound.setFile(1); // Coin sound
            sound.play();
            setCollected(true);
        }
    }

    /**
     * This method is called to check if the gold coin should be drawn.
     * @return True if the gold coin should be drawn, false otherwise.
     */
    @Override
    public boolean shouldDraw() {
        return !isCollected();
    }

    /**
     * This method is called to check if the gold coin should be interacted with.
     * @return True if the gold coin should be interacted with, false otherwise.
     */
    @Override
    public boolean shouldInteract(){
        return (gp.getPlayer().checkCollisionWith(this) && !this.isCollected());
    }
}