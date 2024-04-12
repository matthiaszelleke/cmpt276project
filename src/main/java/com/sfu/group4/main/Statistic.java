package com.sfu.group4.main;

/**
 * Represents the statistics of the game.
 * This class is used to store the score and time of the game.
 * The score is an integer value that represents the player's score.
 * The time is a double value that represents the time taken to complete the game.
 * The time is in seconds.
 * @param score The score of the game.
 * @param time The time taken to complete the game.
 */
public class Statistic {
    private int score;
    private double time;

    /**
     * Constructs a new Statistic instance with default score and time values.
     * The default score is 0 and the default time is 0.
     * The default time is set to 0 to indicate that the game has not been completed.
     */
    public Statistic() {
        this.score = 0;
        this.time = 0;
    }

    /**
     * Constructs a new Statistic instance with the specified score and time values.
     * @param score The score of the game.
     * @param time The time taken to complete the game.
     */
    public Statistic(int score, double time) {
        this.score = score;
        if (time >= 0) {
            this.time = time;
        } else {
            this.time = 0;
        }
    }

    /**
     * Sets the score of the game.
     * @param score The score of the game.
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Gets the score of the game.
     * @return The score of the game.
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Sets the time taken to complete the game.
     * @param time The time taken to complete the game.
     */
    public void setTime(double time) {
        if (time >= 0) {
            this.time = time;
        } else {
            this.time = 0;
        }
    }
    
    /**
     * Gets the time taken to complete the game.
     * @return The time taken to complete the game.
     */
    public double getTime() {
        return this.time;
    }
}
