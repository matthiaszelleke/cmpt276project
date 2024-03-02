package com.sfu.group4.main;
public class Score extends StarvingHero {
    protected int from_time;
    protected int from_coins;
    protected int from_bonus;
    protected int from_punishments;


    int calculateTotal(){
        int total;
        total += from_time;
        total += from_coins;
        total += from_bonus;
        total += from_punishments;
        return total;
    }

    boolean isvalid(){
        if (calculateTotal() < 0){
            return false;
        }
        else {
            return true;
        }
    }
}
