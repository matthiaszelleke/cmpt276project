package com.sfu.group4.Entity.stationary;

public class BonusRewardData extends RewardData{
    private double spawnTime, despawnTime;

    public BonusRewardData(int WorldX, int WorldY, double spawnTime, double despawnTime) {
        super(WorldX, WorldY);
        this.spawnTime = spawnTime;
        this.despawnTime = despawnTime;
    }
    
    public int getWorldX() {
        return super.getWorldX();
    }

    public int getWorldY() {
        return super.getWorldY();
    }

    public double getSpawnTime() {
        return spawnTime;
    }

    public double getDespawnTime() {
        return despawnTime;
    }
    
}