package com.sfu.group4.Entity.stationary;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Screens.Screen;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.GameState;
import com.sfu.group4.main.Sound;

/**
 * This class is for instantiating the endPoint of the game.
 */
public class endObj extends Reward implements Interacts{

    public endObj(GamePanel gp, int worldX, int worldY ){
        super(gp,worldX,worldY,"/EndObj/endObj.png");
    }
    @Override
    public void interact(Player player, Sound sound) {
        if(player.checkCollisionWith(this) && Screen.rewardsLeft == 0){
            sound.setFile(5); // For game over
            sound.play();
            gp.setCurrent_state(GameState.END_STATE);
            this.gp.setThiefCaughtPlayer(false);
            sound.setFile(0);
            sound.stop();
        }
    }
    @Override
    public boolean shouldInteract(){
        return (gp.getPlayer().checkCollisionWith(this) && !this.isCollected());
    }
}
