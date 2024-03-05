package com.sfu.group4.main;


public class Wall extends VisibleInGame{
    protected String colour;
    Wall(String colour){
        this.colour = colour;
    }
    public void setColour(String colour){
        this.colour = colour;
    }
    @Override
    public Position getPosition() {
        return this.position;
    }
}
