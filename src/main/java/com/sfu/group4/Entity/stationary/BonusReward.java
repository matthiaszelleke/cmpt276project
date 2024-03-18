package com.sfu.group4.Entity.stationary;
import com.sfu.group4.main.GamePanel;

public class BonusReward extends Reward{
    public long countdown = 10; //a countdown for how long the reward will last
    long spawnTime = 0; //a time stamp for when the reward was spawned
    long despawnTime = 0; //a time stamp for when the reward will despawn
    public boolean isTimeStampSet = false; //a boolean to check if the time stamp has been set
    boolean isTimeOut = false; //a boolean to check if the reward has timed out

    public BonusReward(GamePanel gp, int worldX, int worldY, String imagePath, long spawnTime, long despawnTime){
        super(gp, worldX, worldY, imagePath);
        this.spawnTime = spawnTime;
        this.despawnTime = despawnTime;
    }

    public void setSpawntime(long spawnTime){
        this.spawnTime = spawnTime;
    }

    public long getSpawntime(){
        return this.spawnTime;
    }

    public void setDespawntime(long despawnTime){
        this.despawnTime = despawnTime;
    }

    public long getDespawntime(){
        return this.despawnTime;
    } 
}
