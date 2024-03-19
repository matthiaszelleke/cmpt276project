package com.sfu.group4.tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.File;


import javax.imageio.ImageIO;

import com.sfu.group4.Entity.stationary.*;
import com.sfu.group4.main.GamePanel;
import java.io.InputStreamReader;

public class tilemanager {
    GamePanel gp;
    public tile[] tile;
    public int mapTileNumber[][];

    public tilemanager(GamePanel gp){
        this.gp = gp;

        tile = new tile[10];


        mapTileNumber = new int[gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();

        loadMap();
    }

    public void getTileImage(){
        
            
            try {
                tile[0] = new tile();
                tile[0].image = ImageIO.read(new File(this.getClass().getResource("/tiles/grass-tile.png").toURI()));

                tile[1] = new tile();
                tile[1].image = ImageIO.read(new File(this.getClass().getResource("/tiles/wall.png").toURI()));
                tile[1].collision = true;

                tile[2] = new tile();
                tile[2].image = ImageIO.read(new File(this.getClass().getResource("/tiles/grass-tile-bush.png").toURI()));
                tile[2].collision = true;

                tile[3] = new tile();
                tile[3].image = ImageIO.read(new File(this.getClass().getResource("/tiles/grass-tile-dead-tree.png").toURI()));
                tile[3].collision = true;

                tile[4] = new tile();
                tile[4].image = ImageIO.read(new File(this.getClass().getResource("/tiles/grass-tile-tree.png").toURI()));
                tile[4].collision = true;

                tile[5] = new tile();
                tile[5].image = ImageIO.read(new File(this.getClass().getResource("/tiles/stone_walk.png").toURI()));
                tile[5].collision = true;

                tile[6] = new tile();
                tile[6].image = ImageIO.read(new File(this.getClass().getResource("/tiles/grass-tile-fence-horizontal.png").toURI()));
                tile[6].collision = true;

                tile[7] = new tile();
                tile[7].image = ImageIO.read(new File(this.getClass().getResource("/tiles/grass-tile-fence-vertical.png").toURI()));
                tile[7].collision = true;

                tile[8] = new tile();
                tile[8].image = ImageIO.read(new File(this.getClass().getResource("/tiles/black-tile.png").toURI()));
                tile[8].collision = true;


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
                            gp.punishments.add(new Puddle(gp, col * gp.tileSize, row * gp.tileSize));
                            break;
                        case 'H': // Pithole
                            gp.punishments.add(new Pithole(gp, col * gp.tileSize, row * gp.tileSize));
                            break;
                        case 'G'://gold coins
                            gp.goldCoins.add(new GoldCoin(gp, col * gp.tileSize, row * gp.tileSize));
                            break;
                        case 'D':
                            spawnAndDespawnTime = br2.readLine();

                            if(spawnAndDespawnTime == null) {
                                System.out.println("Error: Not enough spawn and despawn time for Diamond");
                                break;
                            }

                            String[] spawnAndDespawnTimeArray = spawnAndDespawnTime.split(",");
                            gp.diamonds.add(new Diamond(gp, col * gp.tileSize, row * gp.tileSize, Double.parseDouble(spawnAndDespawnTimeArray[0]), Double.parseDouble(spawnAndDespawnTimeArray[1])));
                            break;
                        case 'E':
                            gp.endPoint = new endObj(gp, col * gp.tileSize, row * gp.tileSize);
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
            int screenPosX = worldX - gp.player.WorldPosX + gp.player.screenX;
            int screenPosY = worldY - gp.player.WorldPosY + gp.player.screenY;

            // Creates Boundary for loading tiles so not all tiles are loaded at once.

            if(worldX + gp.tileSize > gp.player.WorldPosX - gp.player.screenX &&
               worldX - gp.tileSize < gp.player.WorldPosX + gp.player.screenX &&
               worldY + gp.tileSize > gp.player.WorldPosY - gp.player.screenY &&
               worldY - gp.tileSize < gp.player.WorldPosY + gp.player.screenY) {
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
