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
    Font Arial_28;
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
        Arial_28 = new Font("Arial",Font.PLAIN,28);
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
            g2.drawString("Score = "+ gp.player.getScore(),25,35);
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

        if (gp.thiefCaughtPlayer || gp.player.getScore() <= 0) {
            //Make the background colour black
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

            g2.setColor(Color.WHITE);
            //Display "You Lost" message
            String youLostText = "You Lost";
            int x = getXforCentre(youLostText);
            int y = gp.screenHeight / 5;
            g2.drawString(youLostText, x, y);

            g2.setFont(Arial_20);

            if (gp.thiefCaughtPlayer) {
                String thiefCaughtPlayerM1 = "Unforunately you were unable to stay away from those thieves...";
                String thiefCaughtPlayerM2 = "Keep trying, practice makes perfect!";
                int thiefCaughtPlayerM1X = getXforCentre(thiefCaughtPlayerM1);
                int thiefCaughtPlayerM2X = getXforCentre(thiefCaughtPlayerM2);
                int thiefCaughtPlayerM1Y = (int) (0.35 * gp.screenHeight);
                int thiefCaughtPlayerM2Y = (int) (0.4 * gp.screenHeight);
                g2.drawString(thiefCaughtPlayerM1, thiefCaughtPlayerM1X, thiefCaughtPlayerM1Y);
                g2.drawString(thiefCaughtPlayerM2, thiefCaughtPlayerM2X, thiefCaughtPlayerM2Y);
            } else if (gp.player.getScore() < 0) {
                String scoreBelowZeroM1 = "You're score dropped below zero...";
                String scoreBelowZeroM2 = "Watch out for those puddles and pitholes next time!";
                int scoreBelowZeroM1X = getXforCentre(scoreBelowZeroM1);
                int scoreBelowZeroM2X = getXforCentre(scoreBelowZeroM2);
                int scoreBelowZeroM1Y = (int) (0.35 * gp.screenHeight);
                int scoreBelowZeroM2Y = (int) (0.4 * gp.screenHeight);
                g2.drawString(scoreBelowZeroM1, scoreBelowZeroM1X, scoreBelowZeroM1Y);
                g2.drawString(scoreBelowZeroM2, scoreBelowZeroM2X, scoreBelowZeroM2Y);

            }

            String finalScoreMessage = "Your Score: " + gp.player.getScore();
                int finalScoreMessageX = getXforCentre(finalScoreMessage);
                int finalScoreMessageY = (int) (0.6 * gp.screenHeight);
                g2.drawString(finalScoreMessage, finalScoreMessageX, finalScoreMessageY);

                double finalTime = gp.timer.getPlayTime();
                String finalTimeMessage = "Your Time: " + gp.timer.dFormat.format(finalTime);
                int finalTimeMessageX = getXforCentre(finalTimeMessage);
                int finalTimeMessageY = (int) (0.7 * gp.screenHeight);
                g2.drawString(finalTimeMessage, finalTimeMessageX, finalTimeMessageY);
                
        } else {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

            // Now, set the text color to white or another color that contrasts well with black
            g2.setColor(Color.WHITE);

            String youWonText = "You Won";
            int x = getXforCentre(youWonText);
            int y = gp.screenHeight / 5; // Position the text a quarter down the screen
            g2.drawString(youWonText, x, y);

            Font Arial_48 = new Font("Arial", Font.PLAIN, 48);
            g2.setFont(Arial_48);

            //Display title for the Scoreboard
            String scoreboardTitle = "Scoreboard";
            int scoreboardTitleX = gp.screen.getXforCentre(scoreboardTitle);
            int scoreboardTitleY = gp.screenHeight / 3;
            g2.drawString(scoreboardTitle, scoreboardTitleX, scoreboardTitleY);

            //Values to use when drawing Scoreboard background
            Color blue = new Color(0, 102, 204);
            g2.setColor(blue);

            //Drawing Scoreboard background
            int scoreboardX = (int) (0.2 * gp.screenWidth);
            int scoreboardY = (int) (0.35 * gp.screenHeight);
            int scoreboardWidth = (int) (0.6 * gp.screenWidth);
            int scoreboardHeight = (int) (0.5 * gp.screenHeight);
            g2.fillRect(scoreboardX, scoreboardY, scoreboardWidth, scoreboardHeight);


            g2.setFont(Arial_20);
            g2.setColor(Color.BLACK);

            gp.mostRecentStatistics.add(new Statistic(gp.player.getScore(), gp.timer.getPlayTime()));
            ScoreboardManager.saveScores(gp.mostRecentStatistics);

            gp.mostRecentStatistics = ScoreboardManager.loadScores();
            

            //Checking whether to display all the scores or not
            int numOfStatistics;
            if (gp.mostRecentStatistics.size() < gp.maxNumOfStatistics+1) {
                numOfStatistics = gp.mostRecentStatistics.size()-1;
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
            
            String bestScoreMessage = "Best Overall Score: " + String.valueOf(bestScore);
            int bestScoreMessageX = gp.screen.getXforCentre(bestScoreMessage);
            int bestScoreMessageY = (int) (0.4 * gp.screenHeight);
            g2.drawString(bestScoreMessage, bestScoreMessageX, bestScoreMessageY);

            String bestTimeFormatted = gp.timer.dFormat.format(bestTime);
            String bestTimeMessage = "Best Overall Time: " + String.valueOf(bestTimeFormatted);
            int bestTimeMessageX = gp.screen.getXforCentre(bestTimeMessage);
            int bestTimeMessageY = (int) (0.44 * gp.screenHeight);
            g2.drawString(bestTimeMessage, bestTimeMessageX, bestTimeMessageY);


            double yourTime = gp.timer.getPlayTime();
            String yourStatisticMessage = "Your Score: " + gp.player.getScore() + ", Your Time: " + gp.timer.dFormat.format(yourTime);
            int yourStatisticMessageX = getXforCentre(yourStatisticMessage);
            int yourStatisticMessageY = (int) (0.55 * gp.screenHeight);
            g2.drawString(yourStatisticMessage, yourStatisticMessageX, yourStatisticMessageY);

            g2.setFont(Arial_28);
            String mostRecentStatsMessage = "Most Recent Scores/Times";
            int mostRecentStatsMessageX = getXforCentre(mostRecentStatsMessage);
            int mostRecentStatsMessageY = (int) (0.65 * gp.screenHeight);
            g2.drawString(mostRecentStatsMessage, mostRecentStatsMessageX, mostRecentStatsMessageY);

            g2.setFont(Arial_20);
            /*Displaying statistics from the numOfStatistics most recent 
            games */
            for (int i = 0; i < numOfStatistics; i++) {
                Statistic thisStatistic = gp.mostRecentStatistics.get(gp.mostRecentStatistics.size()-2-i);
                String thisTimeFormatted = gp.timer.dFormat.format(thisStatistic.getTime());

                String statisticMessage = "Score: " + thisStatistic.getScore() + ", Time: " + thisTimeFormatted;
                int statisticMessageX = gp.screen.getXforCentre(statisticMessage);
                int statisticMessageY = (int) ((0.7 + 0.04*i) * gp.screenHeight);
                g2.drawString(statisticMessage, statisticMessageX, statisticMessageY);
            }

        }

        /* Play Again Prompt */
        
        g2.setFont(Arial_20);
        g2.setColor(Color.white);
        g2.drawString("Press Enter To Play Again", 260,550);
    }
}
