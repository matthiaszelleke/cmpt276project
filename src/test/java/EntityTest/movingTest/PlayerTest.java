
package EntityTest.movingTest;
import com.sfu.group4.Entity.Direction;
import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.BonusRewardData;
import com.sfu.group4.Entity.stationary.Diamond;
import com.sfu.group4.Entity.stationary.GoldCoin;
import com.sfu.group4.Entity.stationary.Pithole;
import com.sfu.group4.Entity.stationary.Puddle;
import com.sfu.group4.Entity.stationary.RewardData;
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
        RewardData data = new RewardData(0,0);
        mockCoin = new GoldCoin(gp, data);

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
        BonusRewardData bonusData = new BonusRewardData(100,100,0, 50);
        Diamond diamond = new Diamond(gp, bonusData);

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
        RewardData data = new RewardData(100,100);
        endObj end = new endObj(gp, data);

        player.setWorldPosX(100);
        player.setWorldPosY(100);

        player.positionUpdate();

        System.out.println(gp.getCurrent_state());
        
        end.interact(player, sound);


        System.out.println(gp.getCurrent_state());

        assertTrue(player.checkCollisionWith(end) == true);

        verify(gp).setCurrent_state(GameState.END_STATE); // Verifies game state change
        

    }
    @Test
    void testDrawMethodCallsGraphicsDrawImageWithSprite_1() throws IOException {
        // Mock different images for spriteNum 1 and 2
        BufferedImage mockImage1 = mock(BufferedImage.class);
        BufferedImage mockImage2 = mock(BufferedImage.class);
        BufferedImage mockImage3 = mock(BufferedImage.class);
        BufferedImage mockImage4 = mock(BufferedImage.class);

        // Configure mockImageLoader to return different images based on the sprite path
        when(mockImageLoader.loadImage("/player/up1.png")).thenReturn(mockImage1);
        when(mockImageLoader.loadImage("/player/down1.png")).thenReturn(mockImage2);
        when(mockImageLoader.loadImage("/player/left1.png")).thenReturn(mockImage3);
        when(mockImageLoader.loadImage("/player/right1.png")).thenReturn(mockImage4);

        // Update thief to load images with mock loader
        player.getPlayerImage();

        // Test drawing with spriteNum = 1
        player.setDirection(Direction.UP);
        player.spriteNum = 1;
        player.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage1), anyInt(), anyInt(), eq(gp.tileSize), eq(gp.tileSize), any());


        player.setDirection(Direction.DOWN);
        player.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage2), anyInt(), anyInt(), eq(gp.tileSize), eq(gp.tileSize), any());

        player.setDirection(Direction.LEFT);
        player.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage3), anyInt(), anyInt(), eq(gp.tileSize), eq(gp.tileSize), any());


        player.setDirection(Direction.RIGHT);
        player.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage4), anyInt(), anyInt(), eq(gp.tileSize), eq(gp.tileSize), any());
    }

    @Test
    void testDrawMethodCallsGraphicsDrawImageWithSprite_2() throws IOException {
        // Mock different images for spriteNum 1 and 2
        BufferedImage mockImage1 = mock(BufferedImage.class);
        BufferedImage mockImage2 = mock(BufferedImage.class);
        BufferedImage mockImage3 = mock(BufferedImage.class);
        BufferedImage mockImage4 = mock(BufferedImage.class);

        // Configure mockImageLoader to return different images based on the sprite path
        when(mockImageLoader.loadImage("/player/up2.png")).thenReturn(mockImage1);
        when(mockImageLoader.loadImage("/player/down2.png")).thenReturn(mockImage2);
        when(mockImageLoader.loadImage("/player/left2.png")).thenReturn(mockImage3);
        when(mockImageLoader.loadImage("/player/right2.png")).thenReturn(mockImage4);

        // Update thief to load images with mock loader
        player.getPlayerImage();

        // Test drawing with spriteNum = 1
        player.setDirection(Direction.UP);
        player.spriteNum = 2;
        player.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage1), anyInt(), anyInt(), eq(gp.tileSize), eq(gp.tileSize), any());


        player.setDirection(Direction.DOWN);
        player.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage2), anyInt(), anyInt(), eq(gp.tileSize), eq(gp.tileSize), any());

        player.setDirection(Direction.LEFT);
        player.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage3), anyInt(), anyInt(), eq(gp.tileSize), eq(gp.tileSize), any());


        player.setDirection(Direction.RIGHT);
        player.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage4), anyInt(), anyInt(), eq(gp.tileSize), eq(gp.tileSize), any());
    }




}
