package com.sfu.group4.main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

import com.sfu.group4.Entity.Player;
import com.sfu.group4.tile.tilemanager;



public class GamePanel extends JPanel implements Runnable{
    // Screen Settings

    final int OriginalTileSize = 16;
    final int scale = 3;
    public final int tileSize = OriginalTileSize * scale;
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol;
    public final int screenHeight = tileSize * maxScreenRow;

    // World Settings

    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    public final int WorldWidth = tileSize * maxWorldCol;
    public final int WorldHeight = tileSize * maxWorldRow; 

    Thread gameThread;

    KeyHandler keyH = new KeyHandler();

    public Player  player = new Player(this,keyH);

    tilemanager tileM = new tilemanager(this);

    public CollisionChecker ck = new CollisionChecker(this);


    // FPS
    int FPS = 60;

    // player default pos


    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth,screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run(){
        long currentTime;
        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long timer = 0;
        int drawcount = 0;

        while(gameThread != null){
            
            currentTime = System.nanoTime();

            delta += (currentTime - lastTime)/ drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if(delta >= 1){
                update();
                repaint();
                delta--;
                drawcount += 1;
            }
            
            if(timer >= 1000000000){
                System.out.println("FPS: " + drawcount);
                drawcount = 0;
                timer = 0;
            }

        }
    }

    public void update(){
        
       player.update();

    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        tileM.draw(g2);

        player.draw(g2);

        g2.dispose();
    }

}
