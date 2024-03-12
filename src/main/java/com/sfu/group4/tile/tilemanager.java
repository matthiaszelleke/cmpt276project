package com.sfu.group4.tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import com.sfu.group4.main.GamePanel;

public class tilemanager {
    GamePanel gp;
    public tile[] tile;
    public int mapTileNumber[][];

    public tilemanager(GamePanel gp){
        this.gp = gp;

        tile = new tile[10];

        getTileImage();

        mapTileNumber = new int[gp.maxScreenCol][gp.maxScreenRow];

        loadMap();
    }

    public void getTileImage(){
        try{
            tile[0] = new tile();
            tile[0].image = ImageIO.read(new File("src/main/java/res/tiles/grass.png"));

            tile[1] = new tile();
            tile[1].image = ImageIO.read(new File("src/main/java/res/tiles/wall.png"));
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public void loadMap(){
        try{
            //InputStream is = getClass().getResourceAsStream("/res/maps/map01.txt");
            BufferedReader br = new BufferedReader(new FileReader("src/main/java/res/maps/map01.txt"));

            int col = 0;
            int row = 0;
            while(col < gp.maxScreenCol && row < gp.maxScreenRow){
                String line = br.readLine();
                
                while(col < gp.maxScreenCol){
                    String number[] = line.split(" ");

                    int num = Integer.parseInt(number[col]);

                    mapTileNumber[col][row] = num;

                    col++;
   
                }
                if(col == gp.maxScreenCol){
                    col = 0;
                    row++;
                }
            }

            br.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }


    public void draw(Graphics2D g2){

        int col = 0;
        int row = 0;
        int x = 0;
        int y = 0;

        while(col < gp.maxScreenCol && row < gp.maxScreenRow){
            int tileNum = mapTileNumber[col][row];
            g2.drawImage(tile[tileNum].image,x,y,gp.tileSize,gp.tileSize,null);
            col++;
            x += gp.tileSize;

            if(col == gp.maxScreenCol){
                col = 0;
                x = 0;
                row++;
                y += gp.tileSize;
            }
        }
    }
}
