package com.sfu.group4.Entity.stationary;
import com.sfu.group4.main.GamePanel;

public class BonusReward extends Reward{
    double spawnTime = 0; //a time stamp for when the reward was spawned
    double despawnTime = 0; //a time stamp for when the reward will despawn

    public BonusReward(GamePanel gp, int worldX, int worldY, String imagePath, double spawnTime, double despawnTime){
        super(gp, worldX, worldY, imagePath);
        this.spawnTime = spawnTime;
        this.despawnTime = despawnTime;
    }

    public void setSpawntime(double spawnTime){
        this.spawnTime = spawnTime;
    }

    public double getSpawntime(){
        return this.spawnTime;
    }

    public void setDespawntime(double despawnTime){
        this.despawnTime = despawnTime;
    }

    public double getDespawntime(){
        return this.despawnTime;
    } 

    public boolean isSpawned(double currentTime){
        //returns true if the reward is with the range of despawn time
        return currentTime > this.spawnTime && currentTime < this.despawnTime;
    }
}
