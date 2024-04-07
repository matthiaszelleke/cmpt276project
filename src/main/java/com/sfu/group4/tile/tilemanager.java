package com.sfu.group4.tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;


import com.sfu.group4.Entity.stationary.*;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;

import java.io.InputStreamReader;

public class tilemanager {
    GamePanel gp;
    public tile[] tile;
    public int mapTileNumber[][];
    private ImageLoader imageLoader;

    public tilemanager(GamePanel gp){
        this.gp = gp;
        this.imageLoader = gp.getLoader();

        tile = new tile[10];


        mapTileNumber = new int[gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();

        loadMap();
    }

    public void getTileImage(){
        
            
            try {
                tile[0] = new tile(imageLoader.loadImage("/tiles/grass-tile.png"), false);
                //tile[0].image = ImageIO.read(this.getClass().getResource("/tiles/grass-tile.png").toURI().toURL());

                tile[1] = new tile(imageLoader.loadImage("/tiles/wall.png"), true);
                //tile[1].image = ImageIO.read(this.getClass().getResource("/tiles/wall.png").toURI().toURL());
                //tile[1].collision = true;

                tile[2] = new tile(imageLoader.loadImage("/tiles/grass-tile-bush.png"), true);
//                tile[2].image = ImageIO.read(this.getClass().getResource("/tiles/grass-tile-bush.png").toURI().toURL());
//                tile[2].collision = true;

                tile[3] = new tile(imageLoader.loadImage("/tiles/grass-tile-dead-tree.png"), true);
//                tile[3].image = ImageIO.read(this.getClass().getResource("/tiles/grass-tile-dead-tree.png").toURI().toURL());
//                tile[3].collision = true;

                tile[4] = new tile(imageLoader.loadImage("/tiles/grass-tile-tree.png"), true);
//                tile[4].image = ImageIO.read(this.getClass().getResource("/tiles/grass-tile-tree.png").toURI().toURL());
//                tile[4].collision = true;

                tile[5] = new tile(imageLoader.loadImage("/tiles/stone_walk.png"), true);
//                tile[5].image = ImageIO.read(this.getClass().getResource("/tiles/stone_walk.png").toURI().toURL());
//                tile[5].collision = true;

                tile[6] = new tile(imageLoader.loadImage("/tiles/grass-tile-fence-horizontal.png"), true);
//                tile[6].image = ImageIO.read(this.getClass().getResource("/tiles/grass-tile-fence-horizontal.png").toURI().toURL());
//                tile[6].collision = true;

                tile[7] = new tile(imageLoader.loadImage("/tiles/grass-tile-fence-vertical.png"), true);
//                tile[7].image = ImageIO.read(this.getClass().getResource("/tiles/grass-tile-fence-vertical.png").toURI().toURL());
//                tile[7].collision = true;

                tile[8] = new tile(imageLoader.loadImage("/tiles/black-tile.png"), true);
//                tile[8].image = ImageIO.read(this.getClass().getResource("/tiles/black-tile.png").toURI().toURL());
//                tile[8].collision = true;


            } catch (Exception e) {
                e.printStackTrace();
            }
            
        
    }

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
                    switch (cellType) {
                        case 'P': // Puddle
                            gp.getEntityManager().addEntity(new Puddle(gp, col * gp.tileSize, row * gp.tileSize));
                            break;
                        case 'H': // Pithole
                            gp.getEntityManager().addEntity(new Pithole(gp, col * gp.tileSize, row * gp.tileSize));
                            break;
                        case 'G'://gold coins
                            gp.getEntityManager().addEntity(new GoldCoin(gp, col * gp.tileSize, row * gp.tileSize));
                            break;
                        case 'D':
                            spawnAndDespawnTime = br2.readLine();

                            if(spawnAndDespawnTime == null) {
                                System.out.println("Error: Not enough spawn and despawn time for Diamond");
                                break;
                            }

                            String[] spawnAndDespawnTimeArray = spawnAndDespawnTime.split(",");
                            gp.getEntityManager().addEntity(new Diamond(gp, col * gp.tileSize, row * gp.tileSize, Double.parseDouble(spawnAndDespawnTimeArray[0]), Double.parseDouble(spawnAndDespawnTimeArray[1])));
                            break;
                        case 'E':
                            gp.getEntityManager().addEntity(new endObj(gp, col * gp.tileSize, row * gp.tileSize));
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


    public void draw(Graphics2D g2){

        int worldCol = 0;
        int worldRow = 0;

        while(worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow){
            int tileNum = mapTileNumber[worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenPosX = worldX - gp.getPlayer().getWorldPosX() + gp.getPlayer().screenX;
            int screenPosY = worldY - gp.getPlayer().getWorldPosY() + gp.getPlayer().screenY;

            // Creates Boundary for loading tiles so not all tiles are loaded at once.

            if(worldX + gp.tileSize > gp.getPlayer().getWorldPosX() - gp.getPlayer().screenX &&
               worldX - gp.tileSize < gp.getPlayer().getWorldPosX() + gp.getPlayer().screenX &&
               worldY + gp.tileSize > gp.getPlayer().getWorldPosY() - gp.getPlayer().screenY &&
               worldY - gp.tileSize < gp.getPlayer().getWorldPosY() + gp.getPlayer().screenY) {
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
