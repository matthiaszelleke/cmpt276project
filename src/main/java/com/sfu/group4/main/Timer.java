package com.sfu.group4.main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.text.DecimalFormat;

public class Timer{
    GamePanel gp;
    Font Arial_20;
    double playTime;
    public DecimalFormat dFormat = new DecimalFormat("#0.00");

    public Timer(GamePanel gp){
        this.gp = gp;
        Arial_20 = new Font("Arial",Font.PLAIN,20);
        playTime = 0;
    }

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

    public double getPlayTime() {
        return playTime;
    }


}
