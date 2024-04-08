package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public abstract class Screen {

    GamePanel gp;
    public Graphics2D g2;
    public static int rewardsLeft;
    public int rewardsTaken;

    public Screen(GamePanel gp) {
        this.gp = gp;
        rewardsLeft = gp.getEntityManager().getRewards().size();
        rewardsTaken = 0;
    }

    public int getXforCentre(String text){
        int x;
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        x = gp.screenWidth/2 - length/2;
        return x;
    }

    public abstract void draw();
}
