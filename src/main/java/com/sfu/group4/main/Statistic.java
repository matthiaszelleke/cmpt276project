package com.sfu.group4.main;

public class Statistic {
    private int score;
    private double time;

    public Statistic() {
        this.score = 0;
        this.time = 0;
    }

    public Statistic(int score, double time) {
        this.score = score;
        if (time >= 0) {
            this.time = time;
        } else {
            this.time = 0;
        }
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getScore() {
        return this.score;
    }

    public void setTime(double time) {
        if (time >= 0) {
            this.time = time;
        } else {
            this.time = 0;
        }
    }

    public double getTime() {
        return this.time;
    }
}
