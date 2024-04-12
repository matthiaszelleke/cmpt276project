package com.sfu.group4.main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.text.DecimalFormat;

/**
 * Class to display a timer on the play screen
 * Uses the fact that the game updates 60 times a second (60fps) by addding 1/60th of a second every update.
 * @param gp = allows access to update function
 * @param Arial_20 = font of style Arial in size 20
 * @param playTime = time that is displayed on the screen
 */

public class Timer{
    GamePanel gp;
    Font Arial_20;
    double playTime;
    public DecimalFormat dFormat = new DecimalFormat("#0.00");

    /**
     * Constructor for Timer
     * @param gp = allows access to update function
     */
    public Timer(GamePanel gp){
        this.gp = gp;
        Arial_20 = new Font("Arial",Font.PLAIN,20);
        playTime = 0;
    }

    /**
     * Draws the timer on the screen
     * @param g2 = graphics object
     */
    public void draw(Graphics2D g2){
        g2.setFont(Arial_20);
        g2.setColor(Color.white);
        // g2.drawImage(object,gp.tilesize/2,gp.tilesize/2,gp.tilesize,gp.tilesize,null)
        if(gp.getCurrent_state() == GameState.PLAY_STATE){
            playTime += (double)1/60;
            g2.drawString("Time: "+ dFormat.format(playTime),gp.tileSize*14,35);
        }
        if(gp.getCurrent_state() == GameState.PAUSE_STATE){

        }

    
    }

    /**
     * Getter for playTime
     * @return playTime
     */
    public double getPlayTime() {
        return playTime;
    }


}
