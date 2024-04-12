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

    public Thread gameThread;

    KeyHandler keyH = new KeyHandler(this);

    private final ImageLoader imageLoader = new FileImageLoader();
    private Player player = new Player(this, keyH);

    private EntityManager entityManager = new EntityManager(this);
    List<Thief> allThieves = new ArrayList<>();



    private boolean thiefCaughtPlayer = false;

    public tilemanager tileM;

    private CollisionChecker ck = new CollisionChecker(this);

    private TitleScreen titleScreen;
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
    private GameState current_state;
    //private int gameState = 2;

    // FPS
    int FPS = 60;

    // player default pos

    /**
     * Initializes the game panel with predefined settings, including screen size and
     * game world dimensions. It also sets up key listeners and other initial states.
     */
    public GamePanel() throws Exception{
        entityManager = new EntityManager(this);
        current_state = GameState.TITLE_STATE;

        this.setPreferredSize(new Dimension(screenWidth,screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);

        tileM = new tilemanager(this);
        initializeEntities();

    }

    private void initializeEntities() {
        Thief thief1 = new Thief(this, player, allThieves,300, 300, 1);
        Thief thief2 = new Thief(this, player, allThieves, 700, 200, 1);

        entityManager.addEntity(this.player);
        this.player.setDefaultValues();
        entityManager.addEntity(thief1);
        entityManager.addEntity(thief2);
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
        setCurrent_state(GameState.TITLE_STATE);
        //gameState = 1;
        playMusic(0);
    }

    /**
     * Resets the game to its initial state for a new game.
     */
    public void resetGame(){
        entityManager.resetEntities();
        tileM.loadMap();
        initializeEntities();
        timer.playTime = 0;
        Screen.rewardsLeft = entityManager.getRewards().size();
        //gameState = 1;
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
        if(current_state == GameState.PLAY_STATE){
            entityManager.updateEntities();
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
        

        titleScreen.g2 = g2;
        endScreen.g2 = g2;
        playScreen.g2 = g2;
        pauseScreen.g2 = g2;

        if(current_state == GameState.TITLE_STATE){
            titleScreen.draw();
        }
        else if(current_state == GameState.END_STATE){
            //set the background to be white
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, getWidth(), getHeight());

            endScreen.draw();
        }

        else{
            tileM.draw(g2);
            entityManager.drawEntities(g2);
        
            if (current_state == GameState.PAUSE_STATE) {
                pauseScreen.draw();
            } else if (current_state == GameState.PLAY_STATE) {
                playScreen.draw();
            }
            timer.draw(g2);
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

    private void scoreLessThanZeroUpdate(){
        if(player.getScore() < 0){
            sound.setFile(2); // For game over
            sound.play();
            setCurrent_state(GameState.END_STATE);
            //gameState = 3;
            setThiefCaughtPlayer(false);
            sound.setFile(0);
            sound.stop();
        }

    }

    public void setThiefCaughtPlayer(boolean thiefCaughtPlayer) {
        this.thiefCaughtPlayer = thiefCaughtPlayer;
    }

    public boolean getThiefCaughtPlayer(){
        return this.thiefCaughtPlayer;
    }

    public GameState getCurrent_state(){
        return current_state;
    }
    public void setCurrent_state(GameState new_state){
        this.current_state = new_state;
    }
    public EntityManager getEntityManager(){
        return this.entityManager;
    }
    public Player getPlayer(){
        return this.player;
    }

    public TitleScreen getTitleScreen(){
        return this.titleScreen;
    }
    public void setTitleScreen(TitleScreen titleScreen){
        this.titleScreen = titleScreen;
    }
}
