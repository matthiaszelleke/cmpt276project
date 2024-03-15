package com.sfu.group4.Entity.stationary;
import com.sfu.group4.main.GamePanel;

public class BonusReward extends Reward{
    public long countdown = 10000; //a countdown for how long the reward will last
    long spawntime = 0; //a time stamp for when the reward was spawned
    boolean isTimeOut = false; //a boolean to check if the reward has timed out

    public BonusReward(GamePanel gp, int worldX, int worldY, String imagePath){
        super(gp, worldX, worldY, imagePath);
    }

    public void setSpawntime(long spawntime){
        this.spawntime = spawntime;
    }

    public long getSpawntime(){
        return spawntime;
    }
    
}
