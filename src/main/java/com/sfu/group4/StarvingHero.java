package com.sfu.group4;

public class StarvingHero extends MovingCharacter {

    private Score score;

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
            
            case DOWN:
                current_y_pos = position.getY();
                position.setY(current_y_pos - 1);

            case LEFT:
                current_x_pos = position.getX();
                position.setX(current_x_pos - 1);

            case RIGHT:
                current_x_pos = position.getX();
                position.setX(current_x_pos + 1);
        }
    }

    protected Boolean directionValid(Direction d) {
        //to-do later
    }

    /*
        Note: This method is not on class diagram.
              Explain why the method was added on
              the report.
     */
    public Boolean isAlive() {
        return score.isValid();
    }

    public Position getPosition() {
        return super.getPosition();
    }
}
