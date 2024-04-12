package EntityTest.stationaryTest;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.BonusRewardData;
import com.sfu.group4.Entity.stationary.Diamond;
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
 * Test suite for non spawning/despawning properties of bonus rewards (diamonds)
 * Uses mockito for ease of writing and better performance
 * Tests: interacitons with players and making sure.isCollected prevents drawing of collected objects
 */


public class DiamondTest {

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

    Diamond diamond;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(mockPlayer.getWorldPosX()).thenReturn(10);
        when(mockPlayer.getWorldPosY()).thenReturn(10);
        when(mockGamePanel.getLoader()).thenReturn(mockImageLoader);
        when(mockGamePanel.getPlayer()).thenReturn(mockPlayer);
        mockGamePanel.timer = mock(com.sfu.group4.main.Timer.class);
        when(mockGamePanel.timer.getPlayTime()).thenReturn(3.0);
        BonusRewardData data = new BonusRewardData(100, 100, 0, 10);
        diamond = new Diamond(mockGamePanel, data);
        diamond.up1 = mockImage;
    }

    @Test
    void testDiamondInteractionIncreasesScore() {
        when(mockPlayer.checkCollisionWith(diamond)).thenReturn(true);

        diamond.interact(mockPlayer, mockSound);

        verify(mockPlayer).setScore(anyInt());
        verify(mockSound).play();
        assertTrue(diamond.isCollected());
    }

    @Test
    void testShouldDrawWhenNotCollected() {
        // Set up the condition where diamond has not been collected yet
        diamond.setCollected(false);

        assertTrue(diamond.shouldDraw());
    }

    @Test
    void testShouldNotDrawWhenCollected() {
        // Set up the condition where diamond has been collected
        diamond.setCollected(true);

        assertFalse(diamond.shouldDraw());
    }

    @Test
    void testShouldInteractWhenPlayerCollides() {
        when(mockPlayer.checkCollisionWith(diamond)).thenReturn(true);
        diamond.setCollected(true);

        assertFalse(diamond.shouldInteract());
    }

    @Test
    void testShouldNotInteractWhenPlayerDoesNotCollide() {
        when(mockPlayer.checkCollisionWith(diamond)).thenReturn(false);
        diamond.setCollected(false);

        assertFalse(diamond.shouldInteract());
    }

    @Test
    void testShouldInteractWhenPlayerCollidesAndNotCollected() {
        when(mockPlayer.checkCollisionWith(diamond)).thenReturn(true);
        diamond.setCollected(false);

        assertTrue(diamond.shouldInteract());
    }





    
}
