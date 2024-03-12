package com.sfu.group4.Entity;


import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.sfu.group4.main.GamePanel;
public class Thief extends Entity{
    GamePanel gp;
    Player player;

    //constructor
    public Thief(GamePanel gp, Player player, int startX, int startY, int speed){
        this.gp = gp;
        this.player = player;
        this.posX = startX;
        this.posY = startY;
        this.direction = "down";//default initial direction
        this.speed = speed;
        //get image for the thief
    }


}
