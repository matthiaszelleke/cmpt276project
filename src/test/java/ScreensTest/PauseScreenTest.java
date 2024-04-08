package ScreensTest;

import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Screens.*;
import com.sfu.group4.main.EntityManager;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;
import com.sfu.group4.main.*;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;

import org.junit.jupiter.api.BeforeEach;

public class PauseScreenTest {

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

    PauseScreen pauseScreen;
    
    String text;

    @BeforeEach
    void setUp() {
        text = "PAUSED";

        MockitoAnnotations.openMocks(this);

        when(mockGraphics.getFontMetrics()).thenReturn(mockFontMetrics);

        when(mockFontMetrics.getStringBounds(text, mockGraphics)).thenReturn(mockBounds);

        mockBounds = mockFontMetrics.getStringBounds(text, mockGraphics);
        when(mockFontMetrics.getStringBounds(anyString(), any(Graphics.class))).thenReturn(mockBounds);

        when(mockBounds.getWidth()).thenReturn(49.00);

        when(mockGamePanel.getEntityManager()).thenReturn(entityManager);
        
        pauseScreen = new PauseScreen(mockGamePanel, mockGraphics);
    }

    @Test
    void testDraw() {
        pauseScreen.draw();

        int expectedX = pauseScreen.getXforCentre(text);
        int expectedY = mockGamePanel.screenHeight/2;

        verify(mockGraphics).drawString(eq(text), eq(expectedX), eq(expectedY));
         
    }

}
