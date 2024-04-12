package com.sfu.group4.tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;

import com.sfu.group4.Entity.stationary.*;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;

import java.io.InputStreamReader;

/**
 * Class that handles all tile/map loading for the game.
 * @param tile = array of {@link tile} that stores the different types of tiles in the game
 */

public class tilemanager {
    GamePanel gp;
    public tile[] tile;
    public int mapTileNumber[][];
    private ImageLoader imageLoader;

    public tilemanager(GamePanel gp) throws Exception{
        this.gp = gp;
        this.imageLoader = gp.getLoader();

        tile = new tile[9];


        mapTileNumber = new int[gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();

        loadMap();
    }
    /**
     * Loads all the tile images into the tile array
     * @throws IOException
     */

    public void getTileImage() throws IOException{
        
            
                tile[0] = new tile(imageLoader.loadImage("/tiles/grass-tile.png"), false);

                tile[1] = new tile(imageLoader.loadImage("/tiles/wall.png"), true);

                tile[2] = new tile(imageLoader.loadImage("/tiles/grass-tile-bush.png"), true);

                tile[3] = new tile(imageLoader.loadImage("/tiles/grass-tile-dead-tree.png"), true);

                tile[4] = new tile(imageLoader.loadImage("/tiles/grass-tile-tree.png"), true);

                tile[5] = new tile(imageLoader.loadImage("/tiles/stone_walk.png"), true);

                tile[6] = new tile(imageLoader.loadImage("/tiles/grass-tile-fence-horizontal.png"), true);

                tile[7] = new tile(imageLoader.loadImage("/tiles/grass-tile-fence-vertical.png"), true);

                tile[8] = new tile(imageLoader.loadImage("/tiles/black-tile.png"), true);
            
        
    }

    /**
     * Reads text files containing tile array numbers and Letters P,H,G,D for rewards/punishments
     * Then loads all the tiles/objects into an array
     * @param MapTileNumber[][] = 2d  array that holds information on where tiles/objects are placed on the map.
     */

    public void loadMap() {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(this.getClass().getResourceAsStream("/maps/world01.txt")));
            BufferedReader br2 = new BufferedReader(new InputStreamReader(this.getClass().getResourceAsStream("/maps/BonusRewardSpawnDespawnTime.csv")));
            int row = 0;
            String line;
            String spawnAndDespawnTime;
            while ((line = br.readLine()) != null) {
                String[] cells = line.split(" ");
                for (int col = 0; col < cells.length; col++) {
                    char cellType = cells[col].charAt(0);
                    RewardData rewardData;
                    switch (cellType) {
                        case 'P': // Puddle
                            gp.getEntityManager().addEntity(new Puddle(gp, col * gp.tileSize, row * gp.tileSize));
                            break;
                        case 'H': // Pithole
                            gp.getEntityManager().addEntity(new Pithole(gp, col * gp.tileSize, row * gp.tileSize));
                            break;
                        case 'G'://gold coins
                            rewardData = new RewardData(col * gp.tileSize, row * gp.tileSize);
                            gp.getEntityManager().addEntity(new GoldCoin(gp, rewardData));
                            break;
                        case 'D':
                            spawnAndDespawnTime = br2.readLine();
                            if(spawnAndDespawnTime == null) {
                                System.out.println("Error: Not enough spawn and despawn time for Diamond");
                                break;
                            }

                            String[] spawnAndDespawnTimeArray = spawnAndDespawnTime.split(",");
                            BonusRewardData bonusRewardData = new BonusRewardData(col * gp.tileSize, row * gp.tileSize, Double.parseDouble(spawnAndDespawnTimeArray[0]), Double.parseDouble(spawnAndDespawnTimeArray[1]));
                            gp.getEntityManager().addEntity(new Diamond(gp, bonusRewardData));
                            break;
                        case 'E':
                            rewardData = new RewardData(col * gp.tileSize, row * gp.tileSize);
                            gp.getEntityManager().addEntity(new endObj(gp, rewardData));
                            break;
                        default:
                            int tileNum = Integer.parseInt(cells[col]);
                            mapTileNumber[col][row] = tileNum;
                            break;
                    }
                }
                row++;
            }
            br.close();
            br2.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Function responsible for drawing tiles/objects within a certain area of the player
     * Makes it so that not every object is being loaded/updated at once
     * Iterates through columns and when the next index is out of bounds iterates row.
     * @param g2 = drawing library variable
     */


    public void draw(Graphics2D g2){

        int worldCol = 0;
        int worldRow = 0;

        while(worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow){
            int tileNum = mapTileNumber[worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenPosX = worldX - gp.getPlayer().getWorldPosX() + gp.getPlayer().getScreenX();
            int screenPosY = worldY - gp.getPlayer().getWorldPosY() + gp.getPlayer().getScreenY();

            // Creates Boundary for loading tiles so not all tiles are loaded at once.

            if(worldX + gp.tileSize > gp.getPlayer().getWorldPosX() - gp.getPlayer().getScreenX() &&
               worldX - gp.tileSize < gp.getPlayer().getWorldPosX() + gp.getPlayer().getScreenX() &&
               worldY + gp.tileSize > gp.getPlayer().getWorldPosY() - gp.getPlayer().getScreenY() &&
               worldY - gp.tileSize < gp.getPlayer().getWorldPosY() + gp.getPlayer().getScreenY()) {
                g2.drawImage(tile[tileNum].image, screenPosX, screenPosY, gp.tileSize, gp.tileSize, null);
            }
            worldCol++;
           

            if(worldCol == gp.maxWorldCol){
                worldCol = 0;
                worldRow++;
            
            }
        }
    }
}
