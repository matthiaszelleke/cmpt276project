package com.sfu.group4.Entity.stationary;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.GameState;
import com.sfu.group4.main.Sound;

/**
 * This class is for instantiating the endPoint of the game.
 */
public class endObj extends Reward implements Interacts{
    /**
     * Constructs a new endObj instance with specified position and reward data.
     *
     * @param gp The game panel instance.
     * @param data The reward data for the endObj.
     */ 
    public endObj(GamePanel gp, RewardData data){
        super(gp,data,"/EndObj/endObj.png");
    }

    /**
     * This method is called when the player interacts with the endObj.
     */
    @Override
    public void interact(Player player, Sound sound) {
        if(player.checkCollisionWith(this) && gp.getEntityManager().getRewards().size() == 0){
            sound.setFile(5); // For game over
            sound.play();
            gp.setCurrent_state(GameState.END_STATE);
            this.gp.setThiefCaughtPlayer(false);
            sound.setFile(0);
            sound.stop();
        }
    }

    /**
     * This method is called to check if the endObj should be drawn.
     * @return True if the endObj should be drawn, false otherwise.
     */
    @Override
    public boolean shouldInteract(){
        return (gp.getPlayer().checkCollisionWith(this) && !this.isCollected());
    }
}
