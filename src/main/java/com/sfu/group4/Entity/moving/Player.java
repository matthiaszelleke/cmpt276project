package com.sfu.group4.Entity.moving;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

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
public class Player extends Entity {

    /**
     * Key handler for processing player input.
     */
    KeyHandler keyH;

    /**
     * Horizontal and vertical screen positions used to draw the player at the center of the screen.
     */
    public final int screenX;
    public final int screenY;

    /**
     * The player's score.
     */
    public int score;

    /**
     * Constructs a Player instance, initializing key components for player control and representation.
     *
     * @param gp The main game panel
     * @param keyH The key handler for processing input
     */
    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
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

        WorldPosX = 48;// Set player default position
        WorldPosY = 48;
        speed = 4; // set player moving speed
        this.direction = Direction.DOWN; // set player default direction
        this.score = 0;

    }

    /**
     * Updates the player's state, including handling keyboard input for movement and updating sprite animation.
     */
    public void update() {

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
            spriteCount++;
            if(spriteCount > 12){
                if(spriteNum == 1){
                    spriteNum = 2;
                }
                else if(spriteNum == 2){
                    spriteNum = 1;
                }
                spriteCount = 0;
            }

            // check collision for the player
            // if hit the wall, stop moving
            collisionOn = false;
            gp.ck.checkTile(this);

            // if not hit the wall, keep moving
            if (!collisionOn) {
                switch (this.direction) {
                    case UP:
                        WorldPosY -= speed;
                        break;
                    case LEFT:
                        WorldPosX -= speed;
                        break;
                    case RIGHT:
                        WorldPosX += speed;
                        break;
                    case DOWN:
                        WorldPosY += speed;
                        break;
                }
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
            up1 = ImageIO.read(new File("src/main/java/resources/player/up1.png"));
            up2 = ImageIO.read(new File("src/main/java/resources/player/up2.png"));
            down1 = ImageIO.read(new File("src/main/java/resources/player/down1.png"));
            down2 = ImageIO.read(new File("src/main/java/resources/player/down2.png"));
            left1 = ImageIO.read(new File("src/main/java/resources/player/left1.png"));
            left2 = ImageIO.read(new File("src/main/java/resources/player/left2.png"));
            right1 = ImageIO.read(new File("src/main/java/resources/player/right1.png"));
            right2 = ImageIO.read(new File("src/main/java/resources/player/right2.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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
}
