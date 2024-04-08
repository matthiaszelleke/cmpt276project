package ScreensTest;

import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Screens.*;
import com.sfu.group4.main.EntityManager;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.eq;

import org.junit.jupiter.api.BeforeEach;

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
    String scoreText;
    String coinsText;

    @BeforeEach
    void setUp() {
        scoreText = "Score = ";
        coinsText = "Coins Remaining: ";
        
        MockitoAnnotations.openMocks(this);

        when(mockGamePanel.getEntityManager()).thenReturn(entityManager);

        mockGamePanel.player = mockPlayer;

        playScreen = new PlayScreen(mockGamePanel);
        playScreen.g2 = mockGraphics;
    }

    @Test
    void testDraw() {
        playScreen.draw();

        verify(mockGraphics).drawString(eq(scoreText + mockGamePanel.player.getScore()), eq(25) ,eq(35));
        verify(mockGraphics).drawString(eq(coinsText + Screen.rewardsLeft), eq(25) ,eq(65));
    }

}
