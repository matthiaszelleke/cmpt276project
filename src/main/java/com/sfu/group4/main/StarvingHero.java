package com.sfu.group4.main;

public class StarvingHero extends MovingCharacter {

    private Score score;

    //Note: return type different from what's in UML
    protected Boolean move(Direction d) {

        /* assuming that the abstract class MovingCharacter
           has an implemented non-abstract method getPosition() */
        Position position = super.getPosition();

        int current_x_pos;
        int current_y_pos;
        switch(d) {
            case UP:
                current_y_pos = position.getY();
                position.setY(current_y_pos + 1);
                return true;
            
            case DOWN:
                current_y_pos = position.getY();
                position.setY(current_y_pos - 1);
                return true;

            case LEFT:
                current_x_pos = position.getX();
                position.setX(current_x_pos - 1);
                return true;

            case RIGHT:
                current_x_pos = position.getX();
                position.setX(current_x_pos + 1);
                return true;
        }

        return false; //none of the above cases were executed
    }

    protected Boolean directionValid(Direction d) {
        //IMPORTANT: this can not be currently implemented
        //           because I can't check whether there is
        //           a wall in the direction d
        return true;
    }

    protected Boolean directionBlocked(Direction d) {
        return !directionValid(d);
    }

    /*
        Note: This method is not on class diagram.
              Explain why the method was added on
              the report.
     */
    public Boolean isAlive() {
        return score.isvalid();
    }

    /*
        Note: This method was not in the phase 1 UML diagram.
              Mention this change in the report.
    */
    public Position getPosition() {
        return super.getPosition();
    }
}
