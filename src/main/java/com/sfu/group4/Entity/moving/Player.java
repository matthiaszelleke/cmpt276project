package com.sfu.group4.Entity.moving;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.Entity.Direction;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.KeyHandler;

/**
 * Represents the player character in the game, handling input, movement,
 * animation, and collision detection.
 * <p>
 * The player responds to keyboard inputs for movement
 * and displays the appropriate sprite based on the direction and movement state.
 * </p>
 */
public class Player extends Entity implements Moves{

    /**
     * Key handler for processing player input.
     */
    KeyHandler keyH;

    /**
     * Horizontal and vertical screen positions used to draw the player at the center of the screen.
     */
    private final int screenX;
    private final int screenY;

    /**
     * The player's score.
     */
    private int score;

    /**
     * Constructs a Player instance, initializing key components for player control and representation.
     *
     * @param gp The main game panel
     * @param keyH The key handler for processing input
     */
    public Player(GamePanel gp, KeyHandler keyH) {
        super(gp);
        this.keyH = keyH;

        this.score = 0; // initialize score as 0

        solidArea = new Rectangle();
        solidArea.x = 9;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;

        screenX = gp.screenWidth / 2 - gp.tileSize / 2;
        screenY = gp.screenHeight / 2 - gp.tileSize / 2;

        setDefaultValues(); // set player position, speed, direction
        getPlayerImage(); // load player image
    }

    /**
     * Sets default values for the player's attributes.
     */
    public void setDefaultValues() {

        setWorldPosX(48);
        setWorldPosY(48);
        setSpeed(4);
        this.direction = Direction.DOWN; // set player default direction
        this.score = 0;

    }

    /**
     * Updates the player's state, including handling keyboard input for movement and updating sprite animation.
     */
    @Override
    public void positionUpdate() {

        // keyboard input
        // W A S D for movement
        if (keyH.upPressed || keyH.downPressed || keyH.leftPressed
                || keyH.rightPressed) {
            if (keyH.upPressed) {
                this.direction = Direction.UP;
            } else if (keyH.downPressed) {
                this.direction = Direction.DOWN;
            } else if (keyH.leftPressed) {
                this.direction = Direction.LEFT;
            } else if (keyH.rightPressed) {
                this.direction = Direction.RIGHT;
            }

            /// player image changes every 12 frames
            updateSpriteAnimation();
            // check collision for the player
            // if hit the wall, stop moving
            //setCollisionOn(false);
            gp.getCk().checkTile(this);

            // if not hit the wall, keep moving
            if (!isCollisionOn()) {
                switch (this.direction) {
                    case UP:
                        setWorldPosY(getWorldPosY() - getSpeed());
                        break;
                    case LEFT:
                        setWorldPosX(getWorldPosX() - getSpeed());
                        break;
                    case RIGHT:
                        setWorldPosX(getWorldPosX() + getSpeed());
                        break;
                    case DOWN:
                        setWorldPosY(getWorldPosY() + getSpeed());
                        break;
                }
            }

            else{
                setCollisionOn(false);
            }

        }
        

    }

    /**
     * Draws the player's current sprite on the screen based on the player's direction and animation state.
     *
     * @param g2 The {@link Graphics2D} object used for drawing the entity.
     */
    public void draw(Graphics2D g2) {

        BufferedImage image = null;
        switch (this.direction) {
            case UP:
                if (spriteNum == 1) {
                    image = up1;
                }
                if (spriteNum == 2) {
                    image = up2;
                }
                break;
            case LEFT:
                if (spriteNum == 1) {
                    image = left1;
                }
                if (spriteNum == 2) {
                    image = left2;
                }
                break;
            case RIGHT:
                if (spriteNum == 1) {
                    image = right1;
                }
                if (spriteNum == 2) {
                    image = right2;
                }
                break;
            case DOWN:
                if (spriteNum == 1) {
                    image = down1;
                }
                if (spriteNum == 2) {
                    image = down2;
                }
                break;
        }

        g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }

    /**
     * Loads the player's sprite images from the resource directory.
     */
    public void getPlayerImage() {
        try {
            up1 = imageLoader.loadImage("/player/up1.png");
            up2 = imageLoader.loadImage("/player/up2.png");
            down1 = imageLoader.loadImage("/player/down1.png");
            down2 = imageLoader.loadImage("/player/down2.png");
            left1 = imageLoader.loadImage("/player/left1.png");
            left2 = imageLoader.loadImage("/player/left2.png");
            right1 = imageLoader.loadImage("/player/right1.png");
            right2 =  imageLoader.loadImage("/player/right2.png");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Returns the player's score.
     * @return
     */
    public int getScore(){
        return this.score;
    }

    /**
     * Sets the player's score.
     * @param score The player's score
     */
    public void setScore(int score){
        this.score = score;
    }

    /**
     * Returns the player's horizontal screen position.
     * @return 
     */
    public int getScreenX() {
        return screenX;
    }

    /**
     * Returns the player's vertical screen position.
     * @return 
     */
    public int getScreenY() {
        return screenY;
    }
}
