package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public class PauseScreen extends Screen {

    public PauseScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    public void draw() {
        String text = "PAUSED";
        int x = getXforCentre(text);
        int y = gp.screenHeight/2;

        g2.drawString(text, x, y);
    }
}
