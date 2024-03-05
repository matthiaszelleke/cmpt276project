package com.sfu.group4.main;

public abstract class MovingCharacter extends VisibleInGame {
    
    protected String colour;

    protected Direction d;

    protected abstract Boolean move(Direction d);
    protected abstract Boolean directionValid(Direction d);

    protected Boolean directionBlocked(Direction d) {
        return !directionValid(d);
    }

    public Position getPosition(){
        return this.position;
    }
}
