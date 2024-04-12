package EntityTest.stationaryTest;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.GoldCoin;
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
 * Test suite for Regular Rewards (Gold Coins)
 * Uses mockito for ease of writing and better performance
 * Tests: interacitons with players and making sure.isCollected prevents drawing of collected objects
 */

public class GoidCoinTest {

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

    GoldCoin goldCoin;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(mockPlayer.getWorldPosX()).thenReturn(10);
        when(mockPlayer.getWorldPosY()).thenReturn(10);
        when(mockGamePanel.getLoader()).thenReturn(mockImageLoader);
        when(mockGamePanel.getPlayer()).thenReturn(mockPlayer);
        RewardData data = new RewardData(100, 100);
        goldCoin = new GoldCoin(mockGamePanel, data);
        goldCoin.up1 = mockImage;
    }

    @Test
    void testGoldCoinInteractionIncreasesScore() {
        when(mockPlayer.checkCollisionWith(goldCoin)).thenReturn(true);

        goldCoin.interact(mockPlayer, mockSound);

        verify(mockPlayer).setScore(anyInt());
        verify(mockSound).play();
        assertTrue(goldCoin.isCollected());
    }

    @Test
    void testShouldDrawWhenNotCollected() {
        // Set up the condition where gold coin has not been collected yet
        goldCoin.setCollected(false);
        assertTrue(goldCoin.shouldDraw());
    }

    @Test
    void testShouldInteractWhenPlayerCollides() {
        when(mockPlayer.checkCollisionWith(goldCoin)).thenReturn(true);
        goldCoin.setCollected(true);
        assertTrue(!goldCoin.shouldInteract());
    }

    @Test
    void testShouldNotDrawWhenCollected() {
        // Set up the condition where gold coin has been collected
        goldCoin.setCollected(true);
        assertTrue(!goldCoin.shouldDraw());
    }

    @Test
    void testShouldNotInteractWhenNotColliding() {
        // Set up the condition where gold coin has not been collected and player is not colliding
        goldCoin.setCollected(false);
        when(mockPlayer.checkCollisionWith(goldCoin)).thenReturn(false);

        // Expect shouldInteract to return false
        assertFalse(goldCoin.shouldInteract());
    }
    
    
}
