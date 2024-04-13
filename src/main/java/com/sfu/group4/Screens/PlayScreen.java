package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * This class updates the game screen when the player is on the
 * game map and the game is not paused. This class extends 
 * {@link Screen}.
 */
public class PlayScreen extends Screen {

    /**
     * Constructs a new PlayScreen instance and
     * calls the super class' constructor
     * 
     * @param gp The GamePanel instance, used to determine where to draw graphics.
     * @param g2 The Graphics2D instance, used to draw graphics on the screen.
     */
    public PlayScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    /**
     * This method draws graphics on the screen, namely the score
     * and the number of coins remaining, when the player is on the
     * game map and the game is not paused.
     */
    @Override
    public void draw() {
        g2.setColor(Color.WHITE);
        g2.setFont(FontFactory.createFont(20));
        g2.drawString("Score = "+ gp.getPlayer().getScore(),25,35);
        g2.drawString("Coins Remaining: " + rewardsLeft, 25,65 );

        for(int i = 0; i < gp.getEntityManager().getRewards().size(); i++){
                gp.getEntityManager().removeRewards();
                rewardsLeft--;
                rewardsTaken++;

        }

    }

}
