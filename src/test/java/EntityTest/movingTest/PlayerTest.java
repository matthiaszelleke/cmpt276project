
package EntityTest.movingTest;
import com.sfu.group4.Entity.Direction;
import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.Diamond;
import com.sfu.group4.Entity.stationary.GoldCoin;
import com.sfu.group4.Entity.stationary.Pithole;
import com.sfu.group4.Entity.stationary.Puddle;
import com.sfu.group4.Entity.stationary.endObj;
import com.sfu.group4.main.CollisionChecker;
import com.sfu.group4.main.EntityManager;
import com.sfu.group4.resLoader.ImageLoader;
import com.sfu.group4.resLoader.SoundLoader;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.GameState;
import com.sfu.group4.main.KeyHandler;
import com.sfu.group4.main.Sound;

import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * Test suite for player class
 * Tests interactions for movement both in X and Y directions
 * Tests interactions between every entity except thief (done in the thief test suite)
 * Also Tests that inititialization of players are correct.
 * Uses Mockito to mock classes so tests run faster.
 */

public class PlayerTest {



    private GamePanel gp;
    @Mock
    private CollisionChecker ck;

    private GoldCoin mockCoin;

    private KeyHandler kh;


    @Mock
    private ImageLoader mockImageLoader;

    @Mock
    private Graphics2D mockGraphics;

    @Mock
    private BufferedImage mockImage;

    private Player player;

    @Mock
    private Sound sound;

    @Mock
    private SoundLoader mockSoundLoader;

    @Mock
    private EntityManager mockEntityManger;

   


    @BeforeEach
    void setup() throws IOException{
        MockitoAnnotations.openMocks(this);

        gp = mock(GamePanel.class);
        ck = mock(CollisionChecker.class);
        mockCoin = mock(GoldCoin.class);
        mockEntityManger = mock(EntityManager.class);

        when(gp.getEntityManager()).thenReturn(mockEntityManger);
        when(gp.getLoader()).thenReturn(mockImageLoader);
        when(mockImageLoader.loadImage(anyString())).thenReturn(mockImage);
        when(gp.getCk()).thenReturn(ck);
        when(gp.getCurrent_state()).thenReturn(GameState.END_STATE);

        kh = new KeyHandler(gp);
        player = new Player(gp,kh);
        mockCoin = new GoldCoin(gp, 0, 0);

    }


    @Test
    void testDefaultValues(){
        player.setDefaultValues();


        assertTrue(player.getWorldPosX() == 48);
        assertTrue(player.getWorldPosY() == 48);
        assertTrue(player.getSpeed() == 4);
        assertTrue(player.getScore() == 0);
        assertTrue(player.getDirection() == Direction.DOWN);
    }



    @Test
    void testGoldCoinInteraction(){

        player.setScore(0);

        mockCoin.setWorldPosX(100);
        mockCoin.setWorldPosY(100);


        player.setWorldPosX(100);
        player.setWorldPosY(100);

        

        player.positionUpdate();

        mockCoin.interact(player, sound);
        

        assertTrue(player.checkCollisionWith(mockCoin));
        assertTrue(player.getScore() == 100);

        verify(sound).setFile(1); // Checks if the correct sound file is set
        verify(sound).play();     // Checks if the sound is played

    }

    @Test
    void testDiamondInteraction(){
        Diamond diamond = new Diamond(gp,100,100,0, 50);

        player.setWorldPosX(100);
        player.setWorldPosY(100);

        player.positionUpdate();
        diamond.interact(player, sound);

        assertTrue(player.checkCollisionWith(diamond));
        assertTrue(player.getScore() == 500);

        verify(sound).setFile(4); // Checks if the correct sound file is set
        verify(sound).play();     // Checks if the sound is played
    }

    @Test
    void testPuddleInteraction(){
        Puddle puddle = new Puddle(gp, 100, 100);

        player.setWorldPosX(100);
        player.setWorldPosY(100);
        player.setScore(100);

        player.positionUpdate();
        puddle.interact(player, sound);

        assertTrue(player.checkCollisionWith(puddle));
        assertTrue(player.getScore() == 0);

        verify(sound).setFile(3); // Checks if the correct sound file is set
        verify(sound).play();     // Checks if the sound is played
        
    }

    @Test
    void testPitholeInteraction(){
        Pithole pithole = new Pithole(gp, 100, 100);

        player.setWorldPosX(100);
        player.setWorldPosY(100);
        player.setScore(200);

        player.positionUpdate();
        pithole.interact(player, sound);

        assertTrue(player.checkCollisionWith(pithole));
        assertTrue(player.getScore() == 0);

        verify(sound).setFile(3); // Checks if the correct sound file is set
        verify(sound).play();     // Checks if the sound is played
    }

    @Test
    void testPassableTileInteraction(){
        player.setWorldPosY(100);

        kh.upPressed = true;

        player.setCollisionOn(false);

        player.positionUpdate();

        assertTrue(player.getDirection() == Direction.UP);
        assertTrue(player.getWorldPosY() == 96);
    }

    @Test
    void testImpassableTileInteraction(){
        player.setWorldPosX(100);

        kh.rightPressed = true;

        player.setCollisionOn(true);

        player.positionUpdate();

        assertTrue(player.getDirection() == Direction.RIGHT);
        assertTrue(player.getWorldPosX() == 100);

    }

    @Test
    void testEndObjInteraction(){

        endObj end = new endObj(gp, 100, 100);

        player.setWorldPosX(100);
        player.setWorldPosY(100);

        player.positionUpdate();

        System.out.println(gp.getCurrent_state());
        
        end.interact(player, sound);


        System.out.println(gp.getCurrent_state());

        assertTrue(player.checkCollisionWith(end) == true);

        verify(gp).setCurrent_state(GameState.END_STATE); // Verifies game state change
        

    }


    
}
