package com.sfu.group4;

public abstract class MovingCharacter extends VisibleInGame {
    
    protected String colour;

    protected Direction d;

    public Position getPosition() {
        return super.getPosition();
    }
    
    protected abstract Boolean move(Direction d);
    protected abstract Boolean directionValid(Direction d);

    protected Boolean directionBlocked(Direction d) {
        return !directionValid(d);
    }
}
