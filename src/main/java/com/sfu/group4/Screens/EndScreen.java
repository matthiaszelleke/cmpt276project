package com.sfu.group4.Screens;

import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.ScoreboardManager;
import com.sfu.group4.main.Statistic;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

/**
 * Class that handles all drawing logic for end game screen
 * Checks for which way the game was terminated and displays the correct screen.
 * @param gp allows class to access both gamestate
 * @param g2 = graphics variable that allows drawing
 */

public class EndScreen extends Screen {

    public EndScreen(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    /**
     * Draws graphics for the end screen
     */
    @Override
    public void draw() {
        if (gp.getThiefCaughtPlayer() || gp.getPlayer().getScore() <= 0) {
            drawGameLost();
        } else {
            drawGameWon();
        }
    }

    /**
     * Draws graphics for the end screen when
     * the player loses
     */
    public void drawGameLost() {
        drawYouLostMessage();
        
        if (gp.getThiefCaughtPlayer()) {
            drawThiefCaughtPlayer();
        } else{
            drawGotNegativeScore();
        }

        drawFinalScore();
        drawFinalTime();
    }

    /**
     * Draws graphics for the end screen when
     * the player wins
     */
    public void drawGameWon() {

        drawYouWonMessage();
        drawScoreboard();

        g2.setFont(FontFactory.createFont(20));
        g2.drawString("Press Enter To Play Again", 260,550);
    }

    /**
     * Draws the message You Lost
     * on the screen
     */
    public void drawYouLostMessage() {
        g2.setFont(FontFactory.createFont(48));

        //Make the background colour black
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        g2.setColor(Color.WHITE);
        //Display "You Lost" message
        String youLostText = "You Lost";
        int x = getXforCentre(youLostText);
        int y = gp.screenHeight / 5;
        g2.drawString(youLostText, x, y);

        g2.setFont(FontFactory.createFont(20));
    }

    /**
     * Draws a message saying that
     * the player got caught by a thief
     */
    public void drawThiefCaughtPlayer() {
        String thiefCaughtPlayerM1 = "Unforunately you were unable to stay away from those thieves...";
        String thiefCaughtPlayerM2 = "Keep trying, practice makes perfect!";

        int thiefCaughtPlayerM1X = getXforCentre(thiefCaughtPlayerM1);
        int thiefCaughtPlayerM2X = getXforCentre(thiefCaughtPlayerM2);

        int thiefCaughtPlayerM1Y = (int) (0.35 * gp.screenHeight);
        int thiefCaughtPlayerM2Y = (int) (0.4 * gp.screenHeight);

        g2.drawString(thiefCaughtPlayerM1, thiefCaughtPlayerM1X, thiefCaughtPlayerM1Y);
        g2.drawString(thiefCaughtPlayerM2, thiefCaughtPlayerM2X, thiefCaughtPlayerM2Y);
    }

    /**
     * Draws a message saying that
     * the player got a negative score
     */
    public void drawGotNegativeScore() {
        String scoreBelowZeroM1 = "You're score dropped below zero...";
        String scoreBelowZeroM2 = "Watch out for those puddles and pitholes next time!";

        int scoreBelowZeroM1X = getXforCentre(scoreBelowZeroM1);
        int scoreBelowZeroM2X = getXforCentre(scoreBelowZeroM2);

        int scoreBelowZeroM1Y = (int) (0.35 * gp.screenHeight);
        int scoreBelowZeroM2Y = (int) (0.4 * gp.screenHeight);

        g2.drawString(scoreBelowZeroM1, scoreBelowZeroM1X, scoreBelowZeroM1Y);
        g2.drawString(scoreBelowZeroM2, scoreBelowZeroM2X, scoreBelowZeroM2Y);
    }

    /**
     * Draws the final score
     * on the screen.
     */
    public void drawFinalScore() {

        String finalScoreMessage = "Your Score: " + gp.getPlayer().getScore();

        int finalScoreMessageX = getXforCentre(finalScoreMessage);
        int finalScoreMessageY = (int) (0.6 * gp.screenHeight);

        g2.drawString(finalScoreMessage, finalScoreMessageX, finalScoreMessageY);
    }

    /**
     * Draws the final time
     * on the screen.
     */
    public void drawFinalTime() {
        double finalTime = gp.timer.getPlayTime();
        String finalTimeMessage = "Your Time: " + gp.timer.dFormat.format(finalTime);

        int finalTimeMessageX = getXforCentre(finalTimeMessage);
        int finalTimeMessageY = (int) (0.7 * gp.screenHeight);

        g2.drawString(finalTimeMessage, finalTimeMessageX, finalTimeMessageY);
    }

    /**
     * Draws the message You Won
     * on the screen
     */
    public void drawYouWonMessage() {
        g2.setFont(FontFactory.createFont(64));
        g2.setColor(Color.WHITE);
            
        String youWonText = "You Won!!!";
        int x = getXforCentre(youWonText);
        int y = gp.screenHeight / 5; // Position the text a quarter down the screen
        g2.drawString(youWonText, x, y);

        g2.setFont(FontFactory.createFont(48));
    }

    /**
     * Draws the entire scoreboard.
     */
    public void drawScoreboard() {

        drawScoreboardTitle();

        //Values to use when drawing Scoreboard background
        Color brown = new Color(153, 102, 0);
        drawScoreboardBackground(brown);

        Statistic mostRecentStatistic = new Statistic(gp.getPlayer().getScore(), gp.timer.getPlayTime());

        gp.mostRecentStatistics.add(mostRecentStatistic);
        saveScore(mostRecentStatistic);

        gp.mostRecentStatistics = getScores();

        //Checking whether to display all the scores or not
        int numOfStatistics;
        if (gp.mostRecentStatistics.size() < gp.maxNumOfStatistics+1) {
            numOfStatistics = gp.mostRecentStatistics.size()-1;
        } else {
            numOfStatistics = gp.maxNumOfStatistics;
        }

        int bestScore = getBestScore();
        double bestTime = getBestTime();

        drawBestScoreMessage(bestScore);
        drawBestTimeMessage(bestTime);

        double playerTime = gp.timer.getPlayTime();
        drawPlayerScoreAndTimeMessage(gp.getPlayer().getScore(), playerTime);

        System.out.println("Most recent statistics: " + numOfStatistics);
        drawMostRecentScoresAndTimes(numOfStatistics);
    }

    /**
     * Draws the title for the scoreboard.
     */
    public void drawScoreboardTitle() {
        String scoreboardTitle = "Scoreboard";

        int scoreboardTitleX = getXforCentre(scoreboardTitle);
        int scoreboardTitleY = gp.screenHeight / 3;

        g2.drawString(scoreboardTitle, scoreboardTitleX, scoreboardTitleY);
    }

    /**
     * Draws the background for the scoreboard.
     *
     * @param color The color for the scoreboard's background.
     */
    public void drawScoreboardBackground(Color color) {
        g2.setColor(color);

        int scoreboardX = (int) (0.2 * gp.screenWidth);
        int scoreboardY = (int) (0.35 * gp.screenHeight);
        int scoreboardWidth = (int) (0.6 * gp.screenWidth);
        int scoreboardHeight = (int) (0.5 * gp.screenHeight);
        g2.fillRect(scoreboardX, scoreboardY, scoreboardWidth, scoreboardHeight);
    }

    /**
     * Saves a score to a csv file.
     *
     * @param score The score to save to the csv file
     */
    public void saveScore(Statistic score) {
        ScoreboardManager.saveScore(score);
    }

    /**
     * Retrieves the score history from a csv file.
     * 
     * @return an ArrayList of scores read from a csv file
     */
    public ArrayList<Statistic> getScores() {
        return ScoreboardManager.loadScores();
    }

    /**
     * Returns an integer representing the highest score achieved.
     * 
     * @return the highest score achieved
     */
    public int getBestScore() {
        int bestScore = -1000000;
        for (int i = 0; i < gp.mostRecentStatistics.size(); i++) {
            Statistic thisStatistic = gp.mostRecentStatistics.get(i);

            if (thisStatistic.getScore() > bestScore) {
                bestScore = thisStatistic.getScore();
            }
        }

        return bestScore;
    }

    /**
     * Returns a double representing the shortest time taken 
     * to beat the game.
     * 
     * @return the shortest time taken to beat the game
     */
    public double getBestTime() {
        double bestTime = 1000000;
        for (int i = 0; i < gp.mostRecentStatistics.size(); i++) {
            Statistic thisStatistic = gp.mostRecentStatistics.get(i);

            if (thisStatistic.getTime() < bestTime) {
                bestTime = thisStatistic.getTime();
            }
        }

        return bestTime;
    }

    /**
     * Draws a message displaying the highest score achieved
     * 
     * @param bestScore the highest score achieved
     */
    public void drawBestScoreMessage(int bestScore) {
        g2.setFont(FontFactory.createFont(20));
        g2.setColor(Color.BLACK);
        String bestScoreMessage = "Best Overall Score: " + String.valueOf(bestScore);

        int bestScoreMessageX = getXforCentre(bestScoreMessage);
        int bestScoreMessageY = (int) (0.4 * gp.screenHeight);

        g2.drawString(bestScoreMessage, bestScoreMessageX, bestScoreMessageY);
    }

    /**
     * Draws a message displaying the shortest time taken to
     * beat the game.
     * 
     * @param bestTime the shortest time taken to beat the game
     */
    public void drawBestTimeMessage(double bestTime) {
        g2.setFont(FontFactory.createFont(20));
        g2.setColor(Color.BLACK);
        String bestTimeFormatted = gp.timer.dFormat.format(bestTime);
        String bestTimeMessage = "Best Overall Time: " + String.valueOf(bestTimeFormatted);

        int bestTimeMessageX = getXforCentre(bestTimeMessage);
        int bestTimeMessageY = (int) (0.44 * gp.screenHeight);

        g2.drawString(bestTimeMessage, bestTimeMessageX, bestTimeMessageY);
    }

    public void drawPlayerScoreAndTimeMessage(int score, double time) {
        g2.setFont(FontFactory.createFont(20));
        g2.setColor(Color.BLACK);
        String yourStatisticMessage = "Your Score: " + gp.getPlayer().getScore() + ", Your Time: " + gp.timer.dFormat.format(time);

        int yourStatisticMessageX = getXforCentre(yourStatisticMessage);
        int yourStatisticMessageY = (int) (0.55 * gp.screenHeight);

        g2.drawString(yourStatisticMessage, yourStatisticMessageX, yourStatisticMessageY);
    }

    /**
     * Draws the numOfStatistics most recent scores achieved in the game.
     * 
     * @param numOfStatistics the amount of scores to draw
     */
    public void drawMostRecentScoresAndTimes(int numOfStatistics) {
        g2.setFont(FontFactory.createFont(28));
        g2.setColor(Color.BLACK);
        String mostRecentStatsMessage = "Most Recent Scores/Times";

        int mostRecentStatsMessageX = getXforCentre(mostRecentStatsMessage);
        int mostRecentStatsMessageY = (int) (0.65 * gp.screenHeight);

        g2.drawString(mostRecentStatsMessage, mostRecentStatsMessageX, mostRecentStatsMessageY);

        g2.setFont(FontFactory.createFont(20));
        /*Displaying statistics from the numOfStatistics most recent 
        games */
        for (int i = 0; i < numOfStatistics; i++) {
            Statistic thisStatistic = gp.mostRecentStatistics.get(gp.mostRecentStatistics.size()-2-i);
            String thisTimeFormatted = gp.timer.dFormat.format(thisStatistic.getTime());

            String statisticMessage = "Score: " + thisStatistic.getScore() + ", Time: " + thisTimeFormatted;

            int statisticMessageX = getXforCentre(statisticMessage);
            int statisticMessageY = (int) ((0.7 + 0.04*i) * gp.screenHeight);
            
            g2.drawString(statisticMessage, statisticMessageX, statisticMessageY);
        }

    }
}
