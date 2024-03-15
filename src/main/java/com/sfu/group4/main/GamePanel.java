package com.sfu.group4.main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import javax.swing.JPanel;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.moving.Thief;
import com.sfu.group4.Entity.stationary.Pithole;
import com.sfu.group4.Entity.stationary.Puddle;
import com.sfu.group4.Entity.stationary.GoldCoin;
import com.sfu.group4.Entity.stationary.Diamond;
import com.sfu.group4.tile.tilemanager;

import java.awt.GraphicsDevice;



public class GamePanel extends JPanel implements Runnable{
    // Screen Settings

    GraphicsDevice gd = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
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

    KeyHandler keyH = new KeyHandler(this);

    public Player  player = new Player(this,keyH);

    Thief thief1 = new Thief(this,player,300,300,2 );
    //Thief thief2 = new Thief(this,player, 650, 80, 1);

    public ArrayList<Puddle> puddles = new ArrayList<>();

    public ArrayList<Pithole> pitholes = new ArrayList<>();

    public ArrayList<GoldCoin> goldCoins = new ArrayList<>();

    public ArrayList<Diamond> diamonds = new ArrayList<>();

    tilemanager tileM = new tilemanager(this);

    public CollisionChecker ck = new CollisionChecker(this);

    public Screens screen = new Screens(this);

    public Timer timer = new Timer(this);

    
    /// Tile screen = gamestate = 1, Playstate = gamestate = 2, Endstate = gamestate = 3, Pausestate = gamestate = 4
    public int gameState = 2;
  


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

    public void setupGame(){
        gameState = 1;
        puddles.add(new Puddle(this, 300, 100));
        puddles.add(new Puddle(this, 700, 700));
        puddles.add(new Puddle(this, 100, 500));
        puddles.add(new Puddle(this, 1000, 800));
        puddles.add(new Puddle(this, 900, 300));
        puddles.add(new Puddle(this, 400, 900));

        pitholes.add(new Pithole(this, 800, 800));
        pitholes.add(new Pithole(this, 900, 700));
        pitholes.add(new Pithole(this, 400, 300));

        goldCoins.add(new GoldCoin(this, 364, 100));

        diamonds.add(new Diamond(this, 428, 100));

    }

    @Override
    public void run(){
        long currentTime;
        float drawInterval = (float)1000000000/FPS;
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
        if(gameState == 2){
            player.update();
            thief1.update();

            if (player.checkCollisionWith(thief1)){
                gameState = 3;
            }

            for(Puddle puddle: puddles){
                if(player.checkCollisionWith(puddle) && !puddle.isPunishmentApplied()){
                    player.score -= 10;
                    //add a condition to check if score is negative and then end the game
                    puddle.setPunishmentApplied(true);
                } else if (!player.checkCollisionWith(puddle) && puddle.isPunishmentApplied()) {
                    puddle.setPunishmentApplied(false);
                }

            }

            for(Pithole pithole: pitholes){
                if(player.checkCollisionWith(pithole) && !pithole.isPunishmentApplied()){
                    player.score -= 50;
                    //add a condition to check if score is negative and then end the game
                    pithole.setPunishmentApplied(true);
                } else if (!player.checkCollisionWith(pithole) && pithole.isPunishmentApplied()) {
                    pithole.setPunishmentApplied(false);
                }

            }

            for (GoldCoin goldCoin: goldCoins){
                if(player.checkCollisionWith(goldCoin) && !goldCoin.isCollected()){
                    player.score += 100;
                    goldCoin.setCollected(true);
                }
            }

            for (Diamond diamond: diamonds){

            
                if(player.checkCollisionWith(diamond) && !diamond.isCollected()){
                    player.score += 500;
                    diamond.setCollected(true);
                }

                
            }


            //thief2.update();
        }
    }
    public void paintComponent(Graphics g){

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        if(gameState == 1){
            screen.draw(g2);
        }
        else if(gameState == 3){
            screen.draw(g2);
        }

        else if(gameState == 4){
            
        }
        else{
        
        tileM.draw(g2);

        for(Puddle puddle: puddles){
            puddle.draw(g2);
        }

        for(Pithole pithole: pitholes){
            pithole.draw(g2);
        }

        for(GoldCoin goldCoin: goldCoins){
            if (!goldCoin.isCollected()){
            goldCoin.draw(g2);
            }
        }

        for(Diamond diamond: diamonds){

            //if the diamond is first spawned, set the spawntime to the current time
            if (diamond.getSpawntime() == 0){
                diamond.setSpawntime(System.currentTimeMillis());
                continue;
            }

            //if the diamond has been spawned for more than 10 seconds, set it to collected (which mean despawn it)
            if (System.currentTimeMillis() - diamond.getSpawntime() > diamond.countdown){
                diamond.setCollected(true);
                continue;
            }

            if (!diamond.isCollected()){
            diamond.draw(g2);
            }
        }

        player.draw(g2);
        
        screen.draw(g2);

        timer.draw(g2);
    

        thief1.draw(g2);




        //thief2.draw(g2);

        g2.dispose();
    }

}
}