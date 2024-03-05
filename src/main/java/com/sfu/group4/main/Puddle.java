package com.sfu.group4.main;

/**
 * Represents a Puddle in the game, which is a type of stationary item that acts as a trap.
 * Encountering a Puddle results in a score deduction for the hero.
 *
 * @author parneetkaur
 */
public class Puddle extends StationaryItem{

    /**
     * Constructs a Puddle with a specified color and value. The value should be negative
     * to indicate a score deduction when the hero encounters the puddle.
     *
     * @param color The colour of the puddle.
     * @param value The deduction value when the hero encounters the puddle.
     */
    public Puddle(String color, int value){
        super(color, value);// Call to the superclass (StationaryItem) constructor
    }
}
