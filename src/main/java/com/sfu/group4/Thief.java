package com.sfu.group4;

import com.sfu.group4.MovingCharacter;

//to be deleted, only here so Thief can be recognized as a type
public class Thief extends MovingCharacter {

    protected Boolean move(Direction d) {
        
    }

    protected Boolean directionValid(Direction d) {
        
    }

    /*
        Note: This method was not in the phase 1 UML diagram.
              Mention this change in the report.
    */
    public Position getPosition() {
        return super.getPosition();
    }
    
}
