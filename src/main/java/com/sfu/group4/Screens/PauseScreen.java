package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Graphics2D;

import java.awt.Color;

/**
 * This class is responsible for updating the game screen
 * while the game is paused. This class extends {@link Screen}.
 */
public class PauseScreen extends Screen {

    /**
     * Constructs a new PauseScreen instance and
     * calls the super class' constructor
     * 
     * @param gp The GamePanel instance, used to determine where to draw graphics.
     * @param g2 The Graphics2D instance, used to draw the graphics on the game screen.
     */
    public PauseScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    /**
     * This method draws the graphics on the game screen
     * when the game is paused.
     */
    public void draw() {
        g2.setFont(FontFactory.createFont(64));
        g2.setColor(Color.WHITE);
        String text = "PAUSED";
        int x = getXforCentre(text);
        int y = gp.screenHeight/3;

        g2.drawString(text, x, y);
    }
}
