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

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;

import org.junit.jupiter.api.BeforeEach;

/**
 * Test Suite for TitleScreen
 * Tests: basic draw function of the class
 */


public class TitleScreenTest {

    @Mock
    private GamePanel mockGamePanel;
    @Mock
    private Player mockPlayer;
    @Mock
    private Graphics2D mockGraphics;
    @Mock
    private FontMetrics mockFontMetrics;
    @Mock
    private Rectangle2D titleMockBounds;
    @Mock
    private Rectangle2D startMockBounds;
    @Mock
    private Rectangle2D promptMockBounds;
    @Mock
    private EntityManager entityManager;

    private TitleScreen titleScreen;
    private String titleText;
    private String startText;
    private String promptCharacter;


    @BeforeEach
    void setUp() {
        titleText = "! Gold Rush Escape !";
        startText = "START";
        promptCharacter = ">";

        MockitoAnnotations.openMocks(this);

        when(mockGraphics.getFontMetrics()).thenReturn(mockFontMetrics);

        when(mockFontMetrics.getStringBounds(titleText, mockGraphics)).thenReturn(titleMockBounds);
        when(mockFontMetrics.getStringBounds(startText, mockGraphics)).thenReturn(startMockBounds);
        when(mockFontMetrics.getStringBounds(promptCharacter, mockGraphics)).thenReturn(promptMockBounds);
        
        when(mockGamePanel.getEntityManager()).thenReturn(entityManager);

        titleScreen = new TitleScreen(mockGamePanel, mockGraphics);

    }

    @Test
    void testDrawTitleText() {
        titleScreen.drawTitleText();

        int expectedX = titleScreen.getXforCentre(titleText);
        int expectedY = mockGamePanel.tileSize*3;
        verify(mockGraphics).drawString(eq(titleText), eq(expectedX), eq(expectedY));
    }

    @Test
    void testDrawStartText() {
        titleScreen.drawStartText();

        int expectedX = titleScreen.getXforCentre(startText);
        int expectedY = mockGamePanel.tileSize*7;
        verify(mockGraphics).drawString(eq(startText), eq(expectedX), eq(expectedY));

        expectedX = expectedX - mockGamePanel.tileSize;
        verify(mockGraphics).drawString(eq(promptCharacter), eq(expectedX), eq(expectedY));
    }
}
