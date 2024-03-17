package com.sfu.group4.main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Comparator;



public class Screens {
    GamePanel gp;
    Graphics2D g2;
    Font Arial_20;
    Font Arial_48;
    Font Arial_64;
    public int commandNum = 0;
    public boolean gameFinished = false;
    // BufferedImage rewardImage;

    public Screens(GamePanel gp){
        this.gp = gp;
        Arial_20 = new Font("Arial",Font.PLAIN,20);
        Arial_48 = new Font("Arial",Font.PLAIN,48);
        Arial_64 = new Font("Arial",Font.PLAIN,64);
        // Obj object = obj.image;
    }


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
        }
    }

    public void drawPauseScreen() {
        String text = "PAUSED";
        int x = getXforCentre(text);
        int y = gp.screenHeight/2;

        g2.drawString(text, x, y);
    }

    public int getXforCentre(String text){
        int x;
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        x = gp.screenWidth/2 - length/2;
        return x;
    }

    public void drawTitleScreen(){
        g2.setFont(Arial_64);
        String text = "Starving Heros Adventure";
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

        g2.setFont(Arial_48);
        text = "Quit";
        x = getXforCentre(text);
        y = gp.tileSize*9;
        g2.drawString(text,x,y);
        if(commandNum == 1){
            g2.drawString(">",x-gp.tileSize,y);
        }   
    }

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

        System.out.println("Score saving.....");
        ScoreboardManager.saveScores(gp.player.score);

        //gp.mostRecentScores = ScoreboardManager.loadScores();
        /* 
        if (gp.mostRecentScores.isEmpty()) {
            gp.mostRecentScores.add(gp.player.score);
        } else {
            gp.mostRecentScores.set(0, gp.player.score);
        }

        //Checking whether to display all the scores or not
        int numOfScores;
        if (gp.mostRecentScores.size() <= gp.maxNumOfScores) {
            numOfScores = gp.mostRecentScores.size();
        } else {
            numOfScores = gp.maxNumOfScores;
        }

        ArrayList<Integer> sortedScores = new ArrayList<>(gp.mostRecentScores.size());
        for (Integer score : gp.mostRecentScores) {
            sortedScores.add(score);
        }
        sortedScores.sort(Comparator.reverseOrder());
        


        /* Displaying scores from highest to lowest, up to  
        a maximum number of maxNumOfScores scores 
        for (int i = 0; i < numOfScores; i++) {
            String scoreMessage = "Score: " + String.valueOf(sortedScores.get(i));
            int scoreMessageX = gp.screen.getXforCentre(scoreMessage);
            int scoreMessageY = (int) ((0.4 + 0.44*i) * gp.screenHeight);
            g2.drawString(scoreMessage, scoreMessageX, scoreMessageY);
        }
        */
        
    }
}
