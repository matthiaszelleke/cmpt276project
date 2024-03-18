package com.sfu.group4.Entity.stationary;
import com.sfu.group4.main.GamePanel;


public class Diamond extends BonusReward{
    public Diamond(GamePanel gp, int worldX, int worldY, double spawnTime, double despawnTime){
        super(gp, worldX, worldY, "src/main/java/res/rewards/diamond.png", spawnTime, despawnTime);
    } 
}