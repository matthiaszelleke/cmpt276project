package ScreensTest;

import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.GoldCoin;
import com.sfu.group4.Screens.*;
import com.sfu.group4.main.EntityManager;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;

/**
 * Test Suite for PlayScreen
 * Tests: basic draw function of the class
 */

public class PlayScreenTest {

    @Mock
    private GamePanel mockGamePanel;
    @Mock
    private Player mockPlayer;
    @Mock
    private ImageLoader mockImageLoader;
    @Mock
    private Graphics2D mockGraphics;
    @Mock
    private BufferedImage mockImage;
    @Mock
    private FontMetrics mockFontMetrics;
    @Mock
    private Rectangle2D mockBounds;
    @Mock
    private EntityManager entityManager;
    
    private PlayScreen playScreen;
    @Mock
    private ImageLoader imageLoader;

    String scoreText;
    String coinsText;

    @BeforeEach
    void setUp() {
        scoreText = "Score = ";
        coinsText = "Coins Remaining: ";
        
        MockitoAnnotations.openMocks(this);

        mockGamePanel = mock(GamePanel.class);
        mockPlayer = mock(Player.class);
        entityManager = new EntityManager(mockGamePanel);
        imageLoader = mock(ImageLoader.class);

        when(mockGamePanel.getEntityManager()).thenReturn(entityManager);
        when(mockGamePanel.getPlayer()).thenReturn(mockPlayer);
        when(mockGraphics.getFontMetrics()).thenReturn(mockFontMetrics);
        when(mockFontMetrics.getStringBounds(any(), any())).thenReturn(mockBounds);
        when(mockBounds.getWidth()).thenReturn(10.0);
        when(mockGamePanel.getEntityManager()).thenReturn(entityManager);


        playScreen = new PlayScreen(mockGamePanel, mockGraphics);
    }

    @Test
    void testDraw() {
        playScreen.draw();


        verify(mockGraphics).drawString(eq(scoreText + mockGamePanel.getPlayer().getScore()), eq(25) ,eq(35));
        verify(mockGraphics).drawString(eq(coinsText + Screen.rewardsLeft), eq(25) ,eq(65));
    }




}
