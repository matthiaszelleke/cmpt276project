package com.sfu.group4.main;

import com.sfu.group4.Entity.Entity;

/**
 * Handles collision checking for entities within the game. It determines if an entity
 * is about to collide with a tile that is marked as impassable and sets the entity's
 * collision flag accordingly.
 */
public class CollisionChecker {

    /**
     * Reference to the GamePanel instance for accessing game utilities and state,
     * including the tile map to check for collisions against.
     */
    GamePanel gp;

    /**
     * Creates a CollisionChecker with a reference to the game panel.
     *
     * @param gp The game panel instance containing the game state and utilities.
     */
    public CollisionChecker(GamePanel gp){
       this.gp = gp;
    }

    /**
     * Checks if the specified entity is colliding with any impassable tiles based on
     * its current direction of movement. If a collision is detected, the entity's
     * collision flag (boolean collisionOn) is set to true.
     *
     * @param entity The entity to check collisions for.
     */
    public void checkTile(Entity entity){
        int leftWorldX = entity.getWorldPosX() + entity.getSolidArea().x;
        int rightWorldX = entity.getWorldPosX() + entity.getSolidArea().x + entity.getSolidArea().width;
        int topWorldY = entity.getWorldPosY() + entity.getSolidArea().y;
        int botWorldY = entity.getWorldPosY() + entity.getSolidArea().x + entity.getSolidArea().height;

        int leftWorldXCol = leftWorldX/gp.tileSize;
        int rightWorldXCol = rightWorldX/gp.tileSize;
        int topWorldYRow = topWorldY/gp.tileSize;
        int botWorldYRow = botWorldY/gp.tileSize;

        int tileNum1,tileNum2;

        switch(entity.getDirection()){
            case UP:
                topWorldYRow = (topWorldY - entity.getSpeed())/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][topWorldYRow];
                tileNum2 = gp.tileM.mapTileNumber[rightWorldXCol][topWorldYRow];
                if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.setCollisionOn(true);
                }
                break;
            case DOWN:
                botWorldYRow = (botWorldY + entity.getSpeed())/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][botWorldYRow];
                tileNum2 = gp.tileM.mapTileNumber[rightWorldXCol][botWorldYRow];
                if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.setCollisionOn(true);
                }
                break;
            case LEFT:
                leftWorldXCol = (leftWorldX - entity.getSpeed())/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][topWorldYRow];
                tileNum2 = gp.tileM.mapTileNumber[leftWorldXCol][botWorldYRow];
                if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.setCollisionOn(true);
                }
                break;
            case RIGHT:
                rightWorldXCol = (rightWorldX + entity.getSpeed())/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNumber[rightWorldXCol][topWorldYRow];
                tileNum2 = gp.tileM.mapTileNumber[rightWorldXCol][botWorldYRow];
                if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.setCollisionOn(true);
                }
                break;
        }
    }
}