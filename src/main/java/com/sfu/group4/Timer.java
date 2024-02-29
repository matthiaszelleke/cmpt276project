package com.sfu.group4;

public class Timer {

    private Position position;

    private int timeRemaining;
    private int timeInitial;

    public Timer() {
        this.timeInitial = 60;
        this.timeRemaining = 60;
    }

    public Timer(int timeInitial) {
        this.timeInitial = timeInitial;
        this.timeRemaining = timeInitial;
    }

    public int calculateElapsed() {
        return (timeInitial - timeRemaining);
    }

}
