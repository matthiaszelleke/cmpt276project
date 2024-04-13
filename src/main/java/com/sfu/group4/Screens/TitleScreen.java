package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * This class draws the game's title screen.
 * This class extends {@link Screen}.
 */
public class TitleScreen extends Screen {

    private int commandNum = 0;

    /**
     * Constructs a new TitleScreen instance and
     * calls the super class' constructor
     * 
     * @param gp The GamePanel instance, used to determine where to draw graphics.
     * @param g2 The Graphics2D instance, used to draw graphics on the title screen.
     */
    public TitleScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    /**
     * This method draws graphics on the game's title screen.
     */
    @Override
    public void draw() {
        drawTitleText();
        drawStartText();
    }

    /**
     * This method draws a message displaying the game's name.
     */
    public void drawTitleText() {
        g2.setColor(Color.WHITE);
        g2.setFont(FontFactory.createFont(64));
        String text = "! Gold Rush Escape !";
        int x = getXforCentre(text);
        int y = gp.tileSize*3;
        g2.drawString(text,x,y);
    }

    /**
     * This method draws a message displaying Start option.
     */
    public void drawStartText() {
        g2.setFont(FontFactory.createFont(48));
        String text = "START";
        int x = getXforCentre(text);
        int y = gp.tileSize*7;
        g2.drawString(text,x,y);
        g2.drawString(">",x-gp.tileSize,y);
    }

    /**
     * This method returns this title screen's current command number,
     * representing where the prompt character > is drawn.
     * 
     * @return This title screen's command number
     */
    public int getCommandNum() {
        return commandNum;
    }

    /**
     * Sets this title screen's command number (representing where 
     * the prompt character > is drawn) to cmd.
     * 
     * @param cmd The new command number for this title screen.
     */
    public void setCommandNum(int cmd){
        this.commandNum = cmd;
    }
}
