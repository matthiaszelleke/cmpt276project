package com.sfu.group4;

import java.util.ArrayList;

public class GameMap extends VisibleInGame {

    private int width;
    private int length;

    private StarvingHero starvingHero;
    private ArrayList<Thief> thieves;

    private Timer timer;

    private ArrayList<Wall> walls;
    private ArrayList<StationaryItem> stationaryItems;

    public GameMap() {
        this.width = 0;
        this.length = 0;
        this.thieves = new ArrayList<Thief>();
    }

    public GameMap(int width, int length) {
        this.width = width;
        this.length = length;
        this.thieves = new ArrayList<Thief>();

    }

    private Boolean heroCaughtBy(Thief thief) {
        Position heroPosition = starvingHero.getPosition();
        Position thiefPosition = thief.getPosition();

        Boolean sameX = (heroPosition.getX() == thiefPosition.getX());
        Boolean sameY = (heroPosition.getY() == thiefPosition.getY());

        Boolean isCaught = (sameX && sameY);

        return isCaught;
    }

     //parameter list is slightly different from UML diagram
    private Boolean heroCaught() {
        Boolean isCaught = false;
        for (int i = 0; i < thieves.size(); i++) {
            Thief thisThief = thieves.get(i);

            if (heroCaughtBy(thisThief)) {
                isCaught = true;
                break; 
            }
        }
    }
}
