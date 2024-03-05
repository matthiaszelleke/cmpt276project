package com.sfu.group4.main;


/**
 * Represents a thief character in the game that tries to catch the hero
 *
 * @author parneetkaur
 */
public class Thief extends MovingCharacter{

    private StarvingHero hero;//reference to the Main Character object
    private final int gameWidth;
    private final int gameHeight;
    private final Position thief_position;

    /**
     * Constructs a thief with a starting position, color, game board dimensions and a reference to the hero
     *
     * @param startX The starting X coordinate of the Thief
     * @param startY The starting Y coordinate of the Thief
     * @param colour The colour of the Thief
     * @param gameWidth The width of the game board
     * @param gameHeight The height of the game board
     * @param hero A reference to the hero object in the game
     */
    public Thief(int startX, int startY, String colour, int gameWidth, int gameHeight, StarvingHero hero){//include Starving hero object instance as the argument
        this.thief_position = new Position(startX,startY);//defining start position of the thief
        this.colour = colour;
        this.hero = hero;
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
    }

    /**
     * Moves the Thief to a new position closer to the hero if the calculated direction is valid
     *
     * @param d The desired direction to move (ignored in current implementation)
     * @return True if movement is successful, false otherwise
     */
    @Override
    protected Boolean move(Direction d){
        //calculate the new direction towards the hero
        Direction newDirection = calculateDirection();
        //check if new direction is valid
        if(directionValid(newDirection)){
            //update thief's position
            updatePosition(newDirection);
            return true;
        }
        else{
            return false;
        }
    }

    /**
     * Checks if direction is valid for the Thief to move.
     *
     * @param d The direction to be checked.
     * @return True if the specified direction is valid for the Thief to move, false otherwise.
     */
    @Override
    protected Boolean directionValid(Direction d) {
        //check if the new calculated direction is valid for the thief

        //get current x and y positions of the thief
        int newX = this.thief_position.getX();
        int newY = this.thief_position.getY();

        //determine the new position based on the direction
        switch(d){
            case UP:
                newY--;
                break;

            case DOWN:
                newY++;
                break;

            case LEFT:
                newX--;
                break;

            case RIGHT:
                newX++;
                break;
        }


        //return false if enemy moves through the walls or goes out of the game board boundaries
        if(newY<0 || newX<0 || newX > gameWidth || newY > gameHeight || encounterWall()){
            //invalid direction, thief cannot move
            return false;
        }

        return true;
    }

    /**
     * Calculates the optimal direction to move closer to the hero
     *
     * @return The calculated direction, or null of no direction is found
     */

    private Direction calculateDirection(){
        //since we need to move thief closer to a position w.r.t hero's
        Position heroPosition = hero.getPosition();

        //find differences between current position of hero and thief
        int dx = heroPosition.getX() - this.thief_position.getX();
        int dy = heroPosition.getY() - this.thief_position.getY();

        //Decide bw Left and Right
        Direction horizontalDirection = dx > 0 ? Direction.RIGHT : Direction.LEFT;

        //Decide bw Up and Down
        Direction verticalDirection = dy > 0 ? Direction.DOWN : Direction.UP;

        //If horizontal difference is greater, move right or left given that direction is valid
        if(Math.abs(dx) > Math.abs(dy)){
            if (directionValid(horizontalDirection)) {
                return horizontalDirection;
            } else if (directionValid(verticalDirection)) {
                return verticalDirection;
            }
        }
        //else prefer to move vertically up or down
        else {
            if (directionValid(verticalDirection)) {
                return verticalDirection;
            } else if (directionValid(horizontalDirection)) {
                return horizontalDirection;
            }
        }

        //if no valid direction is available
        return null;
    }

    /**
     *
     * Updates the thief's position based on the given direction.
     *
     * @param d The direction d to move the thief.
     */
    private void updatePosition(Direction d){
        switch (d){
            case UP:
                this.thief_position.setY(thief_position.getY() - 1);
                break;
            case DOWN:
                this.thief_position.setY(this.thief_position.getY() + 1);
                break;
            case LEFT:
                this.thief_position.setX(this.thief_position.getX() - 1);
                break;
            case RIGHT:
                this.thief_position.setX(this.thief_position.getX() + 1);
                break;
        }
    }

    /**
     *Check if thief's calculated position is same as wall's position
     *
     * @return True if the thief's position is same as wall's, false otherwise
     */
    private Boolean encounterWall(){
        //check if this X and Y position of the thief has the same position as any of the walls
        //iterate through the list of walls and verify
        return true;
    }

    /**
     *Checks if thief has caught the hero by comparing their positions
     *
     * @return True if the thief's position matches the hero's position, false otherwise
     */
    private Boolean heroCaught(){
        Position heroPosition = hero.getPosition();
        //check if the thief position matches with the hero
        return this.thief_position.getX() == heroPosition.getX() && this.thief_position.getY() == heroPosition.getY();


    }

    /*
        Note: This method was not in the phase 1 UML diagram.
              Mention this change in the report.
    */


    /**
     * Gets the current position of the thief.
     *
     * @return The current position of the thief.
     */
    public Position getPosition() {
        return super.getPosition();
    }

}
