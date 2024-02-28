package com.sfu.group4;
public class Thief extends MovingCharacter{

    //private StarvingHero hero;//reference to the Main Character object

    //constructor for thief
    public Thief(Position startposition, String colour){//include Starving hero object instance as the argument
        this.position = startposition;//defining start position of the thief
        this.colour = colour;
        //this.hero = hero;
    }

    @Override
    protected Boolean move(Direction d){
        if(directionValid(d)){
            //calculateNewPosition w.r.t hero
            //update thief's position
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    protected Boolean directionValid(Direction d) {
        //enemy can not move through the walls
//        if (encounter_Wall()){
//            return false;
//        }
        return true;
    }
}
