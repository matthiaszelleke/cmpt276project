package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public class TitleScreen extends Screen {

    private int commandNum = 0;

    public TitleScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    public void draw() {
        g2.setColor(Color.WHITE);
        g2.setFont(FontFactory.createFont(64));
        String text = "! Gold Rush Escape !";
        int x = getXforCentre(text);
        int y = gp.tileSize*3;
        g2.drawString(text,x,y);

        g2.setFont(FontFactory.createFont(48));
        text = "START";
        x = getXforCentre(text);
        y = gp.tileSize*7;
        g2.drawString(text,x,y);
        if(commandNum == 0){
            g2.drawString(">",x-gp.tileSize,y);
        }

        g2.setFont(FontFactory.createFont(48));
        text = "Quit";
        x = getXforCentre(text);
        y = gp.tileSize*9;
        g2.drawString(text,x,y);
        if(commandNum == 1){
            g2.drawString(">",x-gp.tileSize,y);
        }
        
    }

    public int getCommandNum() {
        return commandNum;
    }

    public void setCommandNum(int cmd){
        this.commandNum = cmd;
    }
}
