package com.sfu.group4.main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.moving.Thief;
import com.sfu.group4.Entity.stationary.*;
import com.sfu.group4.Screens.EndScreen;
import com.sfu.group4.Screens.PauseScreen;
import com.sfu.group4.Screens.PlayScreen;
import com.sfu.group4.Screens.Screen;
import com.sfu.group4.Screens.TitleScreen;
import com.sfu.group4.resLoader.FileImageLoader;
import com.sfu.group4.resLoader.ImageLoader;
import com.sfu.group4.tile.tilemanager;

/**
 * The main panel where the game is controlled. It handles game initialization,
 * the game loop, and updating all game components.
 */
public class GamePanel extends JPanel implements Runnable{
    // Screen Settings

    //GraphicsDevice gd = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
    final int OriginalTileSize = 16;
    final int scale = 3;
    public final int tileSize = OriginalTileSize * scale;
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol;
    public final int screenHeight = tileSize * maxScreenRow;

    // World Settings

    public final int maxWorldCol = 27;
    public final int maxWorldRow = 17;
    public final int WorldWidth = tileSize * maxWorldCol;
    public final int WorldHeight = tileSize * maxWorldRow; 

    Thread gameThread;

    KeyHandler keyH = new KeyHandler(this);

    private final ImageLoader imageLoader = new FileImageLoader();

    public Player  player = new Player(this,keyH);

    // Create a list to hold all thieves
    List<Thief> allThieves = new ArrayList<>();

    // Create Thief instances and pass the list of all thieves
    Thief thief1 = new Thief(this, player, allThieves, 300, 300, 1);
    Thief thief2 = new Thief(this, player, allThieves, 700, 200, 1);

    public boolean thiefCaughtPlayer = false;

    public ArrayList<Punishment> punishments = new ArrayList<>();

    public ArrayList<GoldCoin> goldCoins = new ArrayList<>();

    public ArrayList<Diamond> diamonds = new ArrayList<>();

    public endObj endPoint; //for end Tile of the game in bottom right

    tilemanager tileM = new tilemanager(this);

    private CollisionChecker ck = new CollisionChecker(this);

    public TitleScreen titleScreen;
    public PlayScreen playScreen;
    public EndScreen endScreen;
    public PauseScreen pauseScreen;

    public Timer timer = new Timer(this);

    public Sound sound = new Sound();

    public int maxNumOfStatistics = 3;

    public ArrayList<Statistic> mostRecentStatistics = new ArrayList<>(maxNumOfStatistics);

    
    //Tile screen = gamestate = 1,
    // Playstate = gamestate = 2,
    // Endstate = gamestate = 3
    public int gameState = 2;

    // FPS
    int FPS = 60;

    // player default pos

    /**
     * Initializes the game panel with predefined settings, including screen size and
     * game world dimensions. It also sets up key listeners and other initial states.
     */
    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth,screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    /**
     * Starts the game thread, initiating the game loop.
     */
    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    /**
     * Sets up the game by initializing game state and playing background music.
     */
    public void setupGame(){
        gameState = 1;
        playMusic(0);
    }

    /**
     * Resets the game to its initial state for a new game.
     */
    public void resetGame(){
        player.setDefaultValues();
        goldCoins.clear();
        punishments.clear();
        diamonds.clear();
        tileM.loadMap();
        timer.playTime = 0;
        Screen.rewardsLeft = goldCoins.size();
        thief1.setPosition(300, 300);
        thief2.setPosition(700, 200); 
        gameState = 1;
        ScoreboardManager.times = 0;
    }

    /**
     * The main game loop that updates game logic and renders graphics.
     */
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

    /**
     * Updates the game logic, including player movement, collision detection,
     * and game state changes.
     */
    public void update(){
        if(gameState == 2){
            player.update();
            thief1.update();
            thiefUpdate();
            thief2.update();
            PunishmentUpdate();   
            goldCoinUpdate();
            DiamondUpdate();
            endPointUpdate();
            scoreLessThanZeroUpdate();

        }
    }

    /**
     * Renders the game components on the screen, drawing the current state of the game world.
     *
     * @param g The Graphics object used for drawing.
     */
    public void paintComponent(Graphics g){

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        titleScreen = new TitleScreen(this, g2);
        playScreen = new PlayScreen(this, g2);
        endScreen = new EndScreen(this, g2);
        pauseScreen = new PauseScreen(this, g2);

        if(gameState == 1){
            titleScreen.draw();
        }
        else if(gameState == 3){
            //set the background to be white
            g2.setColor(Color.WHITE);
            g2.fillRect(0, 0, getWidth(), getHeight());

            endScreen.draw();
        }

        else{
        
            tileM.draw(g2);

            for(Punishment punishment: punishments){
                if(!punishment.isPunishmentApplied()) {
                    punishment.draw(g2);
                }
            }

            for(GoldCoin goldCoin: goldCoins){
                if (!goldCoin.isCollected()){
                goldCoin.draw(g2);
                }
            }

            for(Diamond diamond: diamonds){
                if (!diamond.isCollected() && diamond.isSpawned(timer.getPlayTime())){
                diamond.draw(g2);
                }
            }

            endPoint.draw(g2);

            player.draw(g2);
        
            if (gameState == 4) {
                pauseScreen.draw();
            } else if (gameState == 2) {
                playScreen.draw();
            }

            timer.draw(g2);
    
            thief1.draw(g2);

            thief2.draw(g2);

        g2.dispose();
        }

    }

    /**
     * Plays background music.
     *
     * @param i The index of the sound track to play.
     */
    public void playMusic(int i){
        sound.setFile(i);
        sound.play();
        sound.loop();
    }

    /**
     * Stops the current music.
     */
    public void stopMusic(){
        sound.stop();
    }

    public CollisionChecker getCk(){
        return this.ck;
    }

    public ImageLoader getLoader(){
        return this.imageLoader;
    }

    private void goldCoinUpdate(){
        
        for (GoldCoin goldCoin: goldCoins){
            if(player.checkCollisionWith(goldCoin) && !goldCoin.isCollected()){
                sound.setFile(1); // For collecting coins
                sound.play();
                player.setScore(player.getScore() + goldCoin.getScore());
                goldCoin.setCollected(true);
            }
        }

    }

    private void DiamondUpdate(){

        for (Diamond diamond: diamonds){


            if(player.checkCollisionWith(diamond) && !diamond.isCollected() && diamond.isSpawned(timer.getPlayTime())){
                player.setScore(player.getScore() + diamond.getScore());
                sound.setFile(4); // For collecting diamonds as bonus reward
                sound.play();
                diamond.setCollected(true);
            }


        }


    }

    private void PunishmentUpdate(){
        for(Punishment punishment: punishments) {
            if (player.checkCollisionWith(punishment) && !punishment.isPunishmentApplied()) {
                
                player.setScore(player.getScore() - punishment.getPenalty());
                //add a condition to check if score is negative and then end the game
                sound.setFile(3); // For passing through punishment
                sound.play();
                punishment.setPunishmentApplied(true);
            }
        }

    }

    private void endPointUpdate(){
        if(player.checkCollisionWith(endPoint) && Screen.rewardsLeft == 0){
            sound.setFile(5); // For game over
            sound.play();
            gameState = 3;
            thiefCaughtPlayer = false;
            sound.setFile(0);
            sound.stop();
        }


    }

    private void scoreLessThanZeroUpdate(){
        if(player.getScore() < 0){
            sound.setFile(2); // For game over
            sound.play();
            gameState = 3;
            thiefCaughtPlayer = false;
            sound.setFile(0);
            sound.stop();
        }

    }

    private void thiefUpdate(){
        if (player.checkCollisionWith(thief1) || player.checkCollisionWith(thief2)){
            sound.setFile(2); // For game over
            sound.play();
            gameState = 3;
            thiefCaughtPlayer = true;
            sound.setFile(0);
            sound.stop();
        }
    }

    
}
