package com.sfu.group4;

public class Score {

    private int from_time;
    private int from_coins;
    private int from_bonus;
    private int from_punishments;

    private int calculateTotal() {
        return from_time + from_coins + from_bonus + from_punishments;
    }

    private void raiseCoinsBy(int amount) {
        from_coins += amount;
    }

    private void raiseBonusBy(int amount) {
        from_bonus += amount;
    }

    private void raisePunishmentsBy(int amount) {
        from_punishments += amount;
    }

    public Boolean isValid() {
        int totalScore = calculateTotal();
        return totalScore >= 0;
    }

}
