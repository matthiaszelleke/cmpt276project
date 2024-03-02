package com.sfu.group4.main;
public class Timer extends GameMap {
    protected int time_remaining;
    protected int time_initial;
    
    Timer(int time_initial){
        this.time_initial = time_initial;
    }

    int calculateElapsed() {
        return (time_initial - time_remaining);
    }
}
