package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public class PlayScreen extends Screen {

    public PlayScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    public void draw() {
        g2.setColor(Color.WHITE);
        g2.setFont(FontFactory.createFont(20));
        g2.drawString("Score = "+ gp.player.getScore(),25,35);
        g2.drawString("Coins Remaining: " + rewardsLeft, 25,65 );

        for(int i = 0; i < gp.goldCoins.size(); i++){
            if(gp.goldCoins.get(i).isCollected() == true){
                gp.goldCoins.remove(i);
                rewardsLeft--;
                rewardsTaken++;
            }
        }
    }
}
