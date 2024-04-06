package com.sfu.group4.main;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


public class KeyHandler implements KeyListener {

    GamePanel gp;
    public boolean upPressed, downPressed, leftPressed, rightPressed;

    public KeyHandler(GamePanel gp){
        this.gp = gp;
    }

    @Override

    public void keyTyped(KeyEvent e){

    }
    @Override

    public void keyPressed(KeyEvent e){
        int code = e.getKeyCode();

        // TITLE STATE

        if(gp.gameState == 1){
            if(code == KeyEvent.VK_W){
                gp.titleScreen.commandNum--;
                if(gp.titleScreen.commandNum < 0){
                    gp.titleScreen.commandNum = 1;
                }
            }
            if(code == KeyEvent.VK_S){
                gp.titleScreen.commandNum++;
                if(gp.titleScreen.commandNum > 1){
                    gp.titleScreen.commandNum = 0;
                }
            }
            if(code == KeyEvent.VK_ENTER){
                if(gp.titleScreen.commandNum == 0){
                    gp.gameState = 2;
                }
                if(gp.titleScreen.commandNum == 1){
                    System.exit(0);
                }
                
            }
        }
        if(gp.gameState == 3){
            if(code == KeyEvent.VK_ENTER){
               gp.resetGame();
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
            if(gp.gameState == 2){
                gp.gameState = 4;
            }
            else if(gp.gameState == 4){
                gp.gameState = 2;
            }
        }
    }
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
