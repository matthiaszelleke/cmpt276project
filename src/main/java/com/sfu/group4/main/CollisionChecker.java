package com.sfu.group4.main;

import com.sfu.group4.Entity.Entity;

public class CollisionChecker {

    GamePanel gp;

    public CollisionChecker(GamePanel gp){
       this.gp = gp;
    }

    public void checkTile(Entity entity){
        int leftWorldX = entity.WorldPosX + entity.solidArea.x;
        int rightWorldX = entity.WorldPosX + entity.solidArea.x + entity.solidArea.width;
        int topWorldY = entity.WorldPosY + entity.solidArea.y;
        int botWorldY = entity.WorldPosY + entity.solidArea.x + entity.solidArea.height;

        int leftWorldXCol = leftWorldX/gp.tileSize;
        int rightWorldXCol = rightWorldX/gp.tileSize;
        int topWorldYRow = topWorldY/gp.tileSize;
        int botWorldYRow = botWorldY/gp.tileSize;

        int tileNum1,tileNum2;

        switch(entity.getDirection()){
            case UP:
                topWorldYRow = (topWorldY - entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][topWorldYRow];
                tileNum2 = gp.tileM.mapTileNumber[rightWorldXCol][topWorldYRow];
                if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.collisionOn = true;
                }
                break;
            case DOWN:
                botWorldYRow = (botWorldY + entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][botWorldYRow];
                tileNum2 = gp.tileM.mapTileNumber[rightWorldXCol][botWorldYRow];
                if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.collisionOn = true;
                }
                break;
            case LEFT:
                leftWorldXCol = (leftWorldX - entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][topWorldYRow];
                tileNum2 = gp.tileM.mapTileNumber[leftWorldXCol][botWorldYRow];
                if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.collisionOn = true;
                }
                break;
            case RIGHT:
                rightWorldXCol = (rightWorldX + entity.speed)/gp.tileSize;
                tileNum1 = gp.tileM.mapTileNumber[rightWorldXCol][topWorldYRow];
                tileNum2 = gp.tileM.mapTileNumber[rightWorldXCol][botWorldYRow];
                if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true ){
                    entity.collisionOn = true;
                }
                break;
        }



    }
}