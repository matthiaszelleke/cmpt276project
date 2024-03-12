package com.sfu.group4.Entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {

    public int WorldPosX, WorldPosY;
    public int posX, posY;
    public int speed;

    public BufferedImage up1,up2,right1,right2,left1,left2,down1,down2;
    protected direction d;

    public Rectangle solidArea;
    public boolean collisionOn = false;

    public com.sfu.group4.Entity.direction getDirection(){
        return this.d;
    }
}
