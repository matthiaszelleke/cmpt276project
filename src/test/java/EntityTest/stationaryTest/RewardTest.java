package EntityTest.stationaryTest;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.Reward;
import com.sfu.group4.Entity.stationary.RewardData;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.Sound;
import com.sfu.group4.resLoader.ImageLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.awt.*;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

/** 
 * Abstract test suite for any Reward (GoldCoins,Diamonds,EndObj)
 * Tests: Player interactions and drawing conditions.
 */

public class RewardTest {

    @Mock
    private GamePanel mockGamePanel;
    @Mock
    private Player mockPlayer;
    @Mock
    private Sound mockSound;
    @Mock
    private ImageLoader mockImageLoader;
    @Mock
    private Graphics2D mockGraphics;
    @Mock
    private BufferedImage mockImage;

    Reward reward;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(mockPlayer.getWorldPosX()).thenReturn(100);
        when(mockPlayer.getWorldPosY()).thenReturn(100);
        when(mockGamePanel.getLoader()).thenReturn(mockImageLoader);
        when(mockGamePanel.getPlayer()).thenReturn(mockPlayer);
        RewardData data = new RewardData(100, 100);
        reward = new Reward(mockGamePanel, data, "/path/to/image");
        reward.up1 = mockImage;
    }

    @Test
    void testRewardSetDefaultValues() {
        reward.setDefaultValues();
        assertEquals(new Rectangle(0, 0, mockGamePanel.tileSize, mockGamePanel.tileSize), reward.getSolidArea());
    }
    
    @Test
    void testDraw(){
        reward.draw(mockGraphics);
        verify(mockGraphics).drawImage(reward.up1, 0, 0, 48, 48, null);
    }

    @Test
    void testRewardCollisionWithPlayer() {
        //check is collision checking works
        when(mockPlayer.checkCollisionWith(reward)).thenReturn(true);
        assertTrue(mockPlayer.checkCollisionWith(reward));
    }

    @Test
    void testRewardSetAndGetScore() {
        reward.setScore(100);
        assertEquals(100, reward.getScore());
    }

    @Test
    void testRewardIsCollected() {
        reward.setCollected(true);
        assertTrue(reward.isCollected());
    }


    










    
}
