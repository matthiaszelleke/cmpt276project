package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Color;
import java.awt.Graphics2D;

public class TitleScreen extends Screen {

    private int commandNum = 0;

    public TitleScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    public void draw() {
        drawTitleText();
        drawStartText();
    }

    public void drawTitleText() {
        g2.setColor(Color.WHITE);
        g2.setFont(FontFactory.createFont(64));
        String text = "! Gold Rush Escape !";
        int x = getXforCentre(text);
        int y = gp.tileSize*3;
        g2.drawString(text,x,y);
    }

    public void drawStartText() {
        g2.setFont(FontFactory.createFont(48));
        String text = "START";
        int x = getXforCentre(text);
        int y = gp.tileSize*7;
        g2.drawString(text,x,y);
        g2.drawString(">",x-gp.tileSize,y);
    }

    public int getCommandNum() {
        return commandNum;
    }

    public void setCommandNum(int cmd){
        this.commandNum = cmd;
    }
}
