package com.sfu.group4.main;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Handles keyboard input for the game. This includes movement controls for the player character
 * as well as navigation and selection in menus.
 */
public class KeyHandler implements KeyListener {

    /**
     * Reference to the main game panel, allowing the key handler to influence game states
     * and control logic based on keyboard input.
     */
    GamePanel gp;

    /**
     * Flags to track the state of movement keys. They determine if the player is moving
     * in any of the four directions.
     */
    public boolean upPressed, downPressed, leftPressed, rightPressed;

    /**
     * Constructs a KeyHandler with a reference to the GamePanel.
     *
     * @param gp The game panel this key handler will interact with.
     */
    public KeyHandler(GamePanel gp){
        this.gp = gp;
    }

    @Override

    public void keyTyped(KeyEvent e){

    }

    /**
     * Handles the keyPressed event. Updates flags and game state based on the key pressed.
     *
     * @param e The KeyEvent triggered when a key is pressed.
     */
    @Override
    public void keyPressed(KeyEvent e){
        int code = e.getKeyCode();

        // TITLE STATE

        if(gp.getCurrent_state() == GameState.TITLE_STATE){
            if(code == KeyEvent.VK_W){
                gp.getTitleScreen().setCommandNum(gp.getTitleScreen().getCommandNum() - 1);
                if(gp.getTitleScreen().getCommandNum() < 0){
                    gp.getTitleScreen().setCommandNum(1);
                }
            }
            if(code == KeyEvent.VK_S){
                gp.getTitleScreen().setCommandNum(gp.getTitleScreen().getCommandNum() + 1);
                if(gp.getTitleScreen().getCommandNum() > 1){
                    gp.getTitleScreen().setCommandNum(0);
                }
            }
            if(code == KeyEvent.VK_ENTER){
                if(gp.getTitleScreen().getCommandNum() == 0){
                    gp.setCurrent_state(GameState.PLAY_STATE);
                }
                if(gp.getTitleScreen().getCommandNum() == 1){
                    System.exit(0);
                }
                
            }
        }
        if(gp.getCurrent_state() == GameState.END_STATE){
            if(code == KeyEvent.VK_ENTER){
                gp.setCurrent_state(GameState.TITLE_STATE);
               gp.resetGame();
            }
            if(code == KeyEvent.VK_ESCAPE){
                System.exit(0);
            }
        }

        if(code == KeyEvent.VK_W){
            upPressed = true;
        }
        if(code == KeyEvent.VK_S){
            downPressed = true;
        }
        if(code == KeyEvent.VK_A){
            leftPressed = true;
        }
        if(code == KeyEvent.VK_D){
            rightPressed = true;
        }
        if(code == KeyEvent.VK_P){
            /// 2 = play state
            if(gp.getCurrent_state() == GameState.PLAY_STATE){
                gp.setCurrent_state(GameState.PAUSE_STATE);
            }
            else if(gp.getCurrent_state() == GameState.PAUSE_STATE){
                gp.setCurrent_state(GameState.PLAY_STATE);
            }
        }
    }

    /**
     * Handles the keyReleased event. Updates movement flags to false when movement keys are released.
     *
     * @param e The KeyEvent triggered when a key is released.
     */
    @Override
    public void keyReleased(KeyEvent e){
        int code =e.getKeyCode();

        if(code == KeyEvent.VK_W){
            upPressed = false;
        }
        if(code == KeyEvent.VK_S){
            downPressed = false;
        }
        if(code == KeyEvent.VK_A){
            leftPressed = false;
        }
        if(code == KeyEvent.VK_D){
            rightPressed = false;
        }
    }
    
}
