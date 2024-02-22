package main.java;

public class StarvingHero {

    private Score score;

    private Boolean move(Direction d) {

        /* assuming that the abstract class MovingCharacter
           has an implemented non-abstract method getPosition() */
        Position position = super.getPosition();

        switch(d) {
            case UP:
                int current_y_pos = position.getY();
                position.setY(current_y_pos + 1);
        }
    }

    public Boolean isAlive() {
        return score.isValid();
    }
}
