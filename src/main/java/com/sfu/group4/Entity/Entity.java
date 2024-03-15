package com.sfu.group4.Entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {

    public int WorldPosX, WorldPosY;
    public int speed;

    public BufferedImage up1,up2,right1,right2,left1,left2,down1,down2;
    protected Direction direction;

    public Rectangle solidArea;
    public boolean collisionOn = false;

    public int spriteCount = 0;
    public int spriteNum = 1; 

    public Direction getDirection(){
        return this.direction;
    }
}
