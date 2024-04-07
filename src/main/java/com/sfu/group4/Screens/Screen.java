package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public abstract class Screen {

    GamePanel gp;
    Graphics2D g2;
    public static int rewardsLeft;
    public int rewardsTaken;
    public int commandNum = 0;

    public Screen(GamePanel gp, Graphics2D g2) {
        this.gp = gp;
        this.g2 = g2;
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
