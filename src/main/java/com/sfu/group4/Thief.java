package com.sfu.group4;
public class Thief extends MovingCharacter{

    private StarvingHero hero;//reference to the Main Character object

    //constructor for thief
    public Thief(Position startposition, String colour, StarvingHero hero){
        this.position = startposition;//defining start position of the thief
        this.colour = colour;
        this.hero = hero;
    }

}
