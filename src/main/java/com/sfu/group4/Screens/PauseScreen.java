package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Graphics2D;

import java.awt.Color;

public class PauseScreen extends Screen {

    public PauseScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    public void draw() {
        g2.setFont(FontFactory.createFont(64));
        g2.setColor(Color.WHITE);
        String text = "PAUSED";
        int x = getXforCentre(text);
        int y = gp.screenHeight/3;

        g2.drawString(text, x, y);
    }
}
