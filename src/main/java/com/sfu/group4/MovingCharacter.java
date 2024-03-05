package com.sfu.group4;

public abstract class MovingCharacter extends VisibleInGame {
    
    protected String colour;

    protected Direction d;


   

    /*
        Note: This method was not in the phase 1 UML diagram.
              Mention this change in the report.
    */
    public Position getPosition() {
        return super.getPosition();
    }
    
    protected abstract Boolean move(Direction d);
    protected abstract Boolean directionValid(Direction d);

    /*
        Note: This was an abstract method in the phase 1 UML diagram.
              Mention this change in the report.
    */

    protected Boolean directionBlocked(Direction d) {
        return !directionValid(d);
    }
}
