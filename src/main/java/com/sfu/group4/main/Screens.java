package com.sfu.group4.main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

/**
 * Manages and renders the various screens in the game, including the title screen,
 * and end screen. It also handles displaying the score and remaining
 * rewards during gameplay.
 */
public class Screens {
    public static int rewardsLeft;
    public int rewardsTaken;
    GamePanel gp;
    Graphics2D g2;
    Font Arial_20;
    Font Arial_48;
    Font Arial_64;
    public int commandNum = 0;
    public boolean gameFinished = false;

    /**
     * Constructs a Screens object with a reference to the GamePanel.
     * Initializes fonts and sets the initial number of rewards left based on the game panel's state.
     *
     * @param gp The game panel this Screens object will interact with.
     */
    public Screens(GamePanel gp){
        this.gp = gp;
        Arial_20 = new Font("Arial",Font.PLAIN,20);
        Arial_48 = new Font("Arial",Font.PLAIN,48);
        Arial_64 = new Font("Arial",Font.PLAIN,64);
        rewardsLeft = gp.goldCoins.size();
        rewardsTaken = 0;
        // Obj object = obj.image;
    }

    /**
     * The main drawing method that delegates to specific screen drawing methods
     * based on the current game state.
     *
     * @param g2 The Graphics2D object used for drawing.
     */
    public void draw(Graphics2D g2){
        this.g2 = g2;
        g2.setFont(Arial_20);
        g2.setColor(Color.white);
        if(gp.gameState == 1){
            drawTitleScreen();
        }
        if(gp.gameState == 3){
            drawEndScreen();
        }
        if(gp.gameState == 4){
            drawPauseScreen();
        }
        if(gp.gameState == 2){
            g2.drawString("Score = "+ gp.player.score,25,35);
            g2.drawString("Coins Remaining: " + rewardsLeft, 25,65 );

            for(int i = 0; i < gp.goldCoins.size(); i++){
                if(gp.goldCoins.get(i).isCollected() == true){
                    gp.goldCoins.remove(i);
                    rewardsLeft--;
                    rewardsTaken++;
                }
            }
            }

            
        }
    

    public void drawPauseScreen() {
        String text = "PAUSED";
        int x = getXforCentre(text);
        int y = gp.screenHeight/2;

        g2.drawString(text, x, y);
    }

    /**
     * Helper method to calculate the x-coordinate for centering text.
     *
     * @param text The text to be centered.
     * @return The x-coordinate for the leftmost point of the text to ensure it is centered.
     */
    public int getXforCentre(String text){
        int x;
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        x = gp.screenWidth/2 - length/2;
        return x;
    }

    /**
     * Draws the title screen with menu options.
     */
    public void drawTitleScreen(){
        g2.setFont(Arial_64);
        String text = "!Gold Rush Escape!";
        int x = getXforCentre(text);
        int y = gp.tileSize*3;
        g2.drawString(text,x,y);

        g2.setFont(Arial_48);
        text = "START";
        x = getXforCentre(text);
        y = gp.tileSize*7;
        g2.drawString(text,x,y);
        if(commandNum == 0){
            g2.drawString(">",x-gp.tileSize,y);
        }

//        g2.setFont(Arial_48);
//        text = "Quit";
//        x = getXforCentre(text);
//        y = gp.tileSize*9;
//        g2.drawString(text,x,y);
//        if(commandNum == 1){
//            g2.drawString(">",x-gp.tileSize,y);
//        }
    }

    /**
     * Draws the end screen, including the game over message and score summary.
     */
    public void drawEndScreen(){
        // Set the font and color for the end screen text
        g2.setFont(Arial_64);
        g2.setColor(Color.BLACK);
        // Display "Game Over" message
        String gameOverText = "Game Over";
        int x = getXforCentre(gameOverText);
        int y = gp.screenHeight / 5; // Position the text a quarter down the screen
        g2.drawString(gameOverText, x, y);

        Font Arial_48 = new Font("Arial", Font.PLAIN, 48);
        g2.setFont(Arial_48);

        //Display title for the Scoreboard
        String scoreboardTitle = "Scoreboard";
        int scoreboardTitleX = gp.screen.getXforCentre(scoreboardTitle);
        int scoreboardTitleY = gp.screenHeight / 3;
        g2.drawString(scoreboardTitle, scoreboardTitleX, scoreboardTitleY);

        //Values to use when drawing Scoreboard background
        Color brown = new Color(153, 102, 0);
        g2.setColor(brown);

        //Drawing Scoreboard background
        int scoreboardX = (int) (0.2 * gp.screenWidth);
        int scoreboardY = (int) (0.35 * gp.screenHeight);
        int scoreboardWidth = (int) (0.6 * gp.screenWidth);
        int scoreboardHeight = (int) (0.5 * gp.screenHeight);
        g2.fillRect(scoreboardX, scoreboardY, scoreboardWidth, scoreboardHeight);


        g2.setFont(Arial_20);
        g2.setColor(Color.BLACK);

        gp.mostRecentStatistics.add(new Statistic(gp.player.score, gp.timer.playTime));
        ScoreboardManager.saveScores(gp.mostRecentStatistics);

        gp.mostRecentStatistics = ScoreboardManager.loadScores();
        

        //Checking whether to display all the scores or not
        int numOfStatistics;
        if (gp.mostRecentStatistics.size() <= gp.maxNumOfStatistics) {
            numOfStatistics = gp.mostRecentStatistics.size();
        } else {
            numOfStatistics = gp.maxNumOfStatistics;
        }

        int bestScore = -1000000;
        int bestScoreIndex = -1;
        double bestTime = 1000000;
        int bestTimeIndex = -1;
        for (int i = 0; i < gp.mostRecentStatistics.size(); i++) {
            Statistic thisStatistic = gp.mostRecentStatistics.get(i);

            if (thisStatistic.getScore() > bestScore) {
                bestScore = thisStatistic.getScore();
                bestScoreIndex = i;
            }
            if (thisStatistic.getTime() < bestTime) {
                bestTime = thisStatistic.getTime();
                bestTimeIndex = i;
            }
        }
        
        String bestScoreMessage = "Best Score: " + String.valueOf(bestScore);
        int bestScoreMessageX = gp.screen.getXforCentre(bestScoreMessage);
        int bestScoreMessageY = (int) (0.4 * gp.screenHeight);
        g2.drawString(bestScoreMessage, bestScoreMessageX, bestScoreMessageY);

        String bestTimeFormatted = gp.timer.dFormat.format(bestTime);
        String bestTimeMessage = "Best Time: " + String.valueOf(bestTimeFormatted);
        int bestTimeMessageX = gp.screen.getXforCentre(bestTimeMessage);
        int bestTimeMessageY = (int) (0.44 * gp.screenHeight);
        g2.drawString(bestTimeMessage, bestTimeMessageX, bestTimeMessageY);




        /*Displaying statistics from the numOfStatistics most recent 
        games */
        for (int i = 0; i < numOfStatistics; i++) {
            Statistic thisStatistic = gp.mostRecentStatistics.get(i);
            String thisTimeFormatted = gp.timer.dFormat.format(thisStatistic.getTime());

            String statisticMessage = "Score: " + thisStatistic.getScore() + ", Time: " + thisTimeFormatted;
            int statisticMessageX = gp.screen.getXforCentre(statisticMessage);
            int statisticMessageY = (int) ((0.48 + 0.04*i) * gp.screenHeight);
            g2.drawString(statisticMessage, statisticMessageX, statisticMessageY);
        }

        /* Play Again Prompt */
        
        g2.drawString("Press Enter To Play Again", 260,550);
    }
}
