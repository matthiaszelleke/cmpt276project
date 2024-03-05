package com.sfu.group4.main;

/**
 * Represents a PitHole in the game, which is a type of stationary item that acts as a trap.
 * Encountering a PitHole results in a score deduction for the hero, typically more severe point deduction than
 * encountering a puddle.
 *
 * @author parneetkaur
 */
public class Pithole extends StationaryItem{

    /**
     *
     * Constructs a Pit hole with specified colour and value. The value should be negative to indicate
     * point deduction when hero encounters the pit hole.
     *
     * @param color The colour of the pit hole.
     * @param value The score deduction when the hero encounters a pit hole. It should be negative and
     *              larger in magnitude than the value of puddle punishment
     */
    public Pithole(String color, int value){
        super(color, value);// Invoke the superclass (StationaryItem) constructor
    }
}