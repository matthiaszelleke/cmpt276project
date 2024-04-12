package com.sfu.group4.Entity;

import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * An abstract class for all the entities (moving and stationary)in the game.
 * An entity represents any object that exists in the game,
 * characterized by its position and graphical representation.
 */
public abstract class Entity {

    /**
     * The X and Y coordinates of the entity's position in the game world.
     */
    private int WorldPosX, WorldPosY;

    /**
     * Reference to the GamePanel instance that manages the game's main loop, rendering, and overall game state.
     * This allows entities to access and interact with the wider game context.
     */
    protected GamePanel gp;

    protected ImageLoader imageLoader;

    /**
     * The speed at which the entity moves.
     */
    private int speed;

    /**
     * Sprite images for different direction animations.
     */
    public BufferedImage up1,up2,right1,right2,left1,left2,down1,down2;

    /**
     * The current direction that the entity is facing. This is used to determine which set of sprites to display.
     */
    protected Direction direction;

    /**
     * A rectangle that represents the area of the entity that can collide with other objects.
     * This is used for collision detection and response.
     */
    protected Rectangle solidArea;

    /**
     * A flag indicating whether the entity is currently experiencing a collision with another object.
     */
    private boolean collisionOn = false;

    /**
     * A counter used to determine which sprite image to display in an animation sequence.
     */
    protected int spriteCount = 0;

    /**
     * The index of the initial sprite to display from an animation sequence.
     */
    public int spriteNum = 1;

    public Entity(GamePanel gp){
        this.gp = gp;
        this.imageLoader = this.gp.getLoader();
    }

    /**
     * Returns the current direction the entity is facing
     *
     * @return The current {@link Direction} of the entity
     */
    public Direction getDirection(){
        return this.direction;
    }

    /**
     * Returns the X coordinate of the entity's position in the game world.
     * @return The X coordinate of the entity's position
     */
    public int getWorldPosX() {
        return WorldPosX;
    }

    /**
     * Sets the X coordinate of the entity's position in the game world.
     * @param worldPosX The X coordinate of the entity's position
     */
    public void setWorldPosX(int worldPosX) {
        this.WorldPosX = worldPosX;
    }   

    /**
     * Returns the Y coordinate of the entity's position in the game world.
     * @return The Y coordinate of the entity's position
     */
    public int getWorldPosY() {
        return WorldPosY;
    }

    /**
     * Sets the Y coordinate of the entity's position in the game world.
     * @param worldPosY
     */
    public void setWorldPosY(int worldPosY) {
        this.WorldPosY = worldPosY;
    }

    /**
     * Returns the speed at which the entity moves.
     * @return The speed of the entity
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Sets the speed at which the entity moves.
     * @param speed
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }

    /**
     * Returns whether the entity is currently experiencing a collision with another object.
     * @return {@code true} if the entity is colliding with another object, {@code false} otherwise.
     */
    public boolean isCollisionOn() {
        return collisionOn;
    }

    /**
     * Sets whether the entity is currently experiencing a collision with another object.
     * @param collisionOn {@code true} if the entity is colliding with another object, {@code false} otherwise.
     */
    public void setCollisionOn(boolean collisionOn) {
        this.collisionOn = collisionOn;
    }

    /**
     * Returns the solid area of the entity that can collide with other objects.
     * @return The solid area of the entity
     */
    public Rectangle getSolidArea(){
        return solidArea;
    }

    /**
     * Sets the solid area of the entity that can collide with other objects.
     * @param x The solid area of the entity
     */
    public void setSolidArea(Rectangle x){
        this.solidArea = x;
    }
    /**
     * An abstract method that subclasses must implement to set their default values. This includes
     * initializing position, speed, solid area and any other necessary fields.
     */
    public abstract void setDefaultValues();

    /**
     * An abstract method to handle drawing the entity on the screen.
     *
     * @param g2 The {@link Graphics2D} object used for drawing the entity.
     */
    public abstract void draw(Graphics2D g2);

    /**
     * Checks for collision between the player and another entity.
     *
     * @param entity The entity to check collision against.
     * @return {@code true} if the player collides with the specified entity, {@code false} otherwise.
     */
    public boolean checkCollisionWith(Entity entity) {
        // Simple collision detection based on position overlap
        Rectangle playerRect = new Rectangle(this.WorldPosX, this.WorldPosY, this.solidArea.width, this.solidArea.height);
        Rectangle entityRect = new Rectangle(entity.WorldPosX, entity.WorldPosY, entity.solidArea.width, entity.solidArea.height);
        // Check if the rectangles overlap
        return playerRect.intersects(entityRect);
    }

    /**
     * Sets the direction that the entity is facing.
     * @param direction
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    /**
     * An abstract method to update the entity's position and state.
     * This method is called once per game loop iteration.
     * Subclasses should implement their own logic for updating their position and state.
     */
    public boolean shouldDraw() {
        return true;
    }

    /**
     * An abstract method to update the entity's position and state.
     * This method is called once per game loop iteration.
     * Subclasses should implement their own logic for updating their position and state.
     */
    public boolean shouldInteract(){
        return false;
    }

    /**
     * Returns the current sprite number for the entity.
     * @return The current sprite number
     */
    public int getSpriteCount(){
        return spriteCount;
    }

    /**
     * Sets the current sprite number for the entity.
     * @param count The current sprite number
     */
    public void setSpriteCount(int count){
        this.spriteCount = count;
    }

    /**
     * Updates the sprite animation for the entity.
     */
    public void updateSpriteAnimation() {
        spriteCount++;
        if (spriteCount >= 12) {
            spriteNum = spriteNum == 1 ? 2 : 1;
            spriteCount = 0;
        }
    }
}
