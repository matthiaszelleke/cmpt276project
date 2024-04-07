package EntityTest.movingTest;

package EntityTest.movingTest;
import com.sfu.group4.Entity.Direction;
import com.sfu.group4.Entity.Entity;
import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.moving.Thief;
import com.sfu.group4.Entity.stationary.Diamond;
import com.sfu.group4.Entity.stationary.GoldCoin;
import com.sfu.group4.Entity.stationary.Pithole;
import com.sfu.group4.Entity.stationary.Puddle;
import com.sfu.group4.main.CollisionChecker;
import com.sfu.group4.resLoader.ImageLoader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.KeyHandler;

import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PlayerTest {



    private GamePanel gp;
    @Mock
    private CollisionChecker ck;

    private GoldCoin mockCoin;

    private KeyHandler kh;

    private List<Thief> thievesList;


    private Thief thief;


    @Mock
    private ImageLoader mockImageLoader;

    @Mock
    private Graphics2D mockGraphics;

    @Mock
    private BufferedImage mockImage;

    private Player player;


    @BeforeEach
    void setup() throws IOException{
        MockitoAnnotations.openMocks(this);

        gp = mock(GamePanel.class);
        ck = mock(CollisionChecker.class);
        mockCoin = mock(GoldCoin.class);
        thievesList = new ArrayList<>();

        when(gp.getLoader()).thenReturn(mockImageLoader);
        when(mockImageLoader.loadImage(anyString())).thenReturn(mockImage);
        when(gp.getCk()).thenReturn(ck);

        kh = new KeyHandler(gp);
        player = new Player(gp,kh);
        thief = new Thief(gp, player, thievesList, 0, 0, 0);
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
    void testThiefInteraction(){


        player.setWorldPosX(100);
        player.setWorldPosY(100);

        thief.setWorldPosX(100);
        thief.setWorldPosY(100);

        assertTrue(player.checkCollisionWith(thief));

    }

    @Test
    void testGoldCoinInteraction(){
        mockCoin.setWorldPosX(100);
        mockCoin.setWorldPosY(100);


        player.setWorldPosX(100);
        player.setWorldPosY(100);

        player.setScore(0);



        System.out.println(player.getScore());
        player.checkCollisionWith(mockCoin);
        mockCoin.setCollected(false);
        gp.update();

        System.out.println(player.getScore());

        assertTrue(player.checkCollisionWith(mockCoin));
        assertTrue(player.getScore() == 0);

    }

    @Test
    void testDiamondInteraction(){
        Diamond diamond = new Diamond(gp,100,100,0, 50);

        player.setWorldPosX(100);
        player.setWorldPosY(100);

        player.positionUpdate();

        assertTrue(player.checkCollisionWith(diamond));
        ///assertTrue(player.getScore() == 500);
    }

    @Test
    void testPuddleInteraction(){
        Puddle puddle = new Puddle(gp, 100, 100);

        player.setWorldPosX(100);
        player.setWorldPosY(100);
        player.setScore(100);

        player.positionUpdate();

        assertTrue(player.checkCollisionWith(puddle));
        ///assertTrue(player.getScore() == 0);
    }

    @Test
    void testPitholeInteraction(){
        Pithole pithole = new Pithole(gp, 100, 100);

        player.setWorldPosX(100);
        player.setWorldPosY(100);
        player.setScore(200);

        player.positionUpdate();

        assertTrue(player.checkCollisionWith(pithole));
       /// assertTrue(player.getScore() == 0);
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
        player.setWorldPosY(100);

        kh.downPressed = true;

        player.setCollisionOn(true);

        player.positionUpdate();

        assertTrue(player.getDirection() == Direction.DOWN);
        assertTrue(player.getWorldPosY() == 100);

    }
}
