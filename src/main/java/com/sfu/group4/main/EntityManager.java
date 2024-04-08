package com.sfu.group4.main;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.Entity.moving.Moves;
import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.moving.Thief;
import com.sfu.group4.Entity.stationary.GoldCoin;
import com.sfu.group4.Entity.stationary.Interacts;
import com.sfu.group4.Entity.stationary.Punishment;
import com.sfu.group4.Entity.stationary.Reward;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

public class EntityManager {
    private List<Entity> entities = new ArrayList<>();
    private GamePanel gp;

    private List<Reward> rewards = new ArrayList<>();

    public EntityManager(GamePanel gp) {
        this.gp = gp;
    }

    public void addEntity(Entity entity) {
        entities.add(entity);
    }

    public void resetEntities() {
        entities.clear();
    }

    public void drawEntities(Graphics2D g2) {
        for (Entity entity : entities) {
            if(entity.shouldDraw()){
                entity.draw(g2);
            }
        }
    }

    public void updateEntities(){
        for (Entity entity : entities) {
            if(entity instanceof Interacts){
                if(entity.shouldInteract()){
                    ((Interacts) entity).interact(this.gp.getPlayer(), this.gp.sound);
                }
            }
            if(entity instanceof Moves){
                ((Moves) entity).positionUpdate();
            }
        }
    }

    public List<Reward> getRewards(){
        List<Reward> rewards = new ArrayList<>();
        for (Entity entity : entities) {
            if (entity instanceof GoldCoin && !((GoldCoin) entity).isCollected()) {
                rewards.add((Reward) entity);
            }
        }
        return rewards;
    }

    public void removeRewards(){
        for (Entity entity : entities) {
            if (entity instanceof GoldCoin && ((GoldCoin) entity).isCollected()) {
                rewards.remove((Reward) entity);
            }
        }
    }

    public List<Entity> getEntities(){
        return entities;
    }

}
