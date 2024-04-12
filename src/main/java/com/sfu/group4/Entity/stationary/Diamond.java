package com.sfu.group4.Entity.stationary;
import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.Sound;

/**
 * Represents a diamond reward in the game, which is a type of bonus reward
 * that players can collect to gain a significant score boost.
 *
 * Diamonds have both spawn and despawn times, making them available only for a limited duration.
 * This class extends {@link BonusReward}.
 */
public class Diamond extends BonusReward implements Interacts {

    /**
     * Constructs a new Diamond instance with specified position and bonus reward data.
     *
     * @param gp The game panel instance.
     * @param data The bonus reward data for the diamond.
     */
    public Diamond(GamePanel gp, BonusRewardData data){
        super(gp, data,"/rewards/diamond.png");
        // Set a high score value for collecting a diamond as compared to regular gold coins.
        this.setScore(500);
    }
    @Override
    public void interact(Player player, Sound sound) {
        if (!isCollected()) {
            player.setScore(player.getScore() + this.getScore());
            sound.setFile(4); // For collecting diamonds as bonus reward
            sound.play();
            this.setCollected(true);
        }
    }
    @Override
    public boolean shouldDraw() {
        return !isCollected() && isSpawned(gp.timer.getPlayTime());
    }
    @Override
    public boolean shouldInteract(){
        return (gp.getPlayer().checkCollisionWith(this) && !this.isCollected() && this.isSpawned(gp.timer.getPlayTime()));
    }
}