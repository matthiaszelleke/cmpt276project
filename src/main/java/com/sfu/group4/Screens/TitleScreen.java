package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public class TitleScreen extends Screen {

    public int commandNum = 0;

    public TitleScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    public void draw() {
        drawTitle();
        drawStartOption();
        drawQuitOption();   
    }

    public void drawTitle() {
        g2.setColor(Color.WHITE);
        g2.setFont(FontFactory.createFont(64));
        String text = "! Gold Rush Escape !";
        int x = getXforCentre(text);
        int y = gp.tileSize*3;
        g2.drawString(text,x,y);
    }

    public void drawStartOption() {
        g2.setFont(FontFactory.createFont(48));
        String text = "START";
        int x = getXforCentre(text);
        int y = gp.tileSize*7;
        g2.drawString(text,x,y);
        if(commandNum == 0){
            g2.drawString(">",x-gp.tileSize,y);
        }
    }

    public void drawQuitOption() {
        g2.setFont(FontFactory.createFont(48));
        String text = "Quit";
        int x = getXforCentre(text);
        int y = gp.tileSize*9;
        g2.drawString(text,x,y);
        if(commandNum == 1){
            System.out.println(x-gp.tileSize + ", " + y);
            g2.drawString(">",x-gp.tileSize,y);
        }
    }
}
