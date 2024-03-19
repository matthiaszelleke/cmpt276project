package com.sfu.group4.Entity.stationary;

import com.sfu.group4.main.GamePanel;

/**
 * This class is for instantiating the endPoint of the game.
 */
public class endObj extends Reward{

    public endObj(GamePanel gp, int worldX, int worldY ){
        super(gp,worldX,worldY,"src/main/java/resources/EndObj/endObj.png");
    }
}
