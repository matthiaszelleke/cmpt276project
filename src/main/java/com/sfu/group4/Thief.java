package com.sfu.group4;
<<<<<<< HEAD
public class Thief extends MovingCharacter{

    //private StarvingHero hero;//reference to the Main Character object
    private final int gameWidth;
    private final int gameHeight;

    //constructor for thief
    public Thief(Position startposition, String colour, int gameWidth, int gameHeight){//include Starving hero object instance as the argument
        this.position = startposition;//defining start position of the thief
        this.colour = colour;
        //this.hero = hero;
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
    }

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

    @Override
    protected Boolean directionValid(Direction d) {
        //check if the new calculated direction is valid for the thief

        //get current x and y positions of the thief
        int newX = this.position.getX();
        int newY = this.position.getY();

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
        if(newY<0 || newX<0 || newX > gameWidth || newY > gameHeight || encounterWall(newX, newY)){
            //invalid direction, thief cannot move
            return false;
        }

        return true;
    }

    private Direction calculateDirection(){

    }

    private void updatePosition(Direction d){

    }

    private Boolean encounterWall(int Xpos, int Ypos){
        //check if this X and Y position of the thief has the same position as any of the walls
        //iterate through the list of walls and verify
    }

    /*
        Note: This method was not in the phase 1 UML diagram.
              Mention this change in the report.
    */
    public Position getPosition() {
        return super.getPosition();
    }
}
