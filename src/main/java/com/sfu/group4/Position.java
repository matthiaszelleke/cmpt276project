package com.sfu.group4;

public class Position {
    
    private int x_pos;
    private int y_pos;



    public Position() {
        x_pos = 0;
        y_pos = 0;
    }

    /*
        Note: This method was not in the phase 1 UML diagram.
              Mention this change in the report.
    */
    public Position(int initialX, int initialY) {
        x_pos = initialX;
        y_pos = initialY;
    }
    
    private Boolean isValid() {
        /* 
           Assuming that the possible
           values for x and y coordinates
           in the game map are x >= 0,
           y >= 0

           If we want to use a different
           coordinate system for the map
           we can update the lines of
           code that check validity in
           the isValid_() methods

           Note: Used to check whether the
                current position of an
                object is 
        */
        Boolean x_valid = (x_pos >= 0);
        Boolean y_valid = (y_pos >= 0);

        return (x_valid && y_valid);
    }

    /* 
        Note: Method not in UML diagram, mention
              this in the report
              
        Note: Used to check whether an
              (x,y) position supplied
              by user is valid
    */
    private Boolean isValid(int x, int y) {
        Boolean x_valid = (x >= 0);
        Boolean y_valid = (y >= 0);

        return (x_valid && y_valid);
    }


    /*
        Note: This method was not in the phase 1 UML diagram.
              Mention this change in the report.
    */

    private Boolean isValidX(int x) {
        return x_pos >= 0;
    }



    /*
        Note: This method was not in the phase 1 UML diagram.
              Mention this change in the report.

    private Boolean isValidY(int y) {
        return y_pos >= 0;
    }

    public int getX() {
        return x_pos;
    }

    public int getY() {
        return y_pos;
    }

    public void setX(int new_x) {
        if (isValidX(new_x)) {
            x_pos = new_x;
        }
    }

    public void setY(int new_y) {
        if (isValidY(new_y)) {
            y_pos = new_y;
        }
    }
}
