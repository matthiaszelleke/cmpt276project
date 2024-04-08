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

public class TitleScreenTest {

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

    private TitleScreen titleScreen;
    private String titleText;
    private String startText;
    private String quitText;
    private String promptCharacter;

    @BeforeEach
    void setUp() {
        titleText = "! Gold Rush Escape !";
        startText = "START";
        quitText = "Quit";
        promptCharacter = ">";

        MockitoAnnotations.openMocks(this);

        when(mockGamePanel.getEntityManager()).thenReturn(entityManager);

        mockGamePanel.player = mockPlayer;

        when(mockGraphics.getFontMetrics()).thenReturn(mockFontMetrics);

        when(mockFontMetrics.getStringBounds(anyString(), any(Graphics.class))).thenReturn(mockBounds);

        

        titleScreen = new TitleScreen(mockGamePanel);
        titleScreen.g2 = mockGraphics;
    }

    @Test
    void testDrawTitle() {
        mockBounds = mockFontMetrics.getStringBounds(titleText, mockGraphics);

        titleScreen.drawTitle();

        int expectedX = titleScreen.getXforCentre(titleText);
        int expectedY = mockGamePanel.tileSize*3;
        verify(mockGraphics).drawString(eq(titleText), eq(expectedX) ,eq(expectedY));
    }

    @Test
    void testDrawStartOption() {
        titleScreen.drawStartOption();

        int expectedXStart = titleScreen.getXforCentre(startText);
        int expectedYStart = mockGamePanel.tileSize*7;
        verify(mockGraphics).drawString(eq(startText), eq(expectedXStart) ,eq(expectedYStart));

        int expectedXPromptC = titleScreen.getXforCentre(promptCharacter) - mockGamePanel.tileSize;
        int expectedYPromptC = mockGamePanel.tileSize*7;
        verify(mockGraphics).drawString(eq(promptCharacter), eq(expectedXPromptC) ,eq(expectedYPromptC));
    }

    /*NOTE: Uncomment this once I pull the code from 
             remote repo which fixes the Quit button on title screen
    @Test
    void testDrawQuitOption() {
        titleScreen.drawQuitOption();

        int expectedXQuit = titleScreen.getXforCentre(quitText);
        int expectedYQuit = mockGamePanel.tileSize*9;
        verify(mockGraphics).drawString(eq(quitText), eq(expectedXQuit) ,eq(expectedYQuit));

        int expectedXPromptC = expectedXQuit - mockGamePanel.tileSize;
        int expectedYPromptC = mockGamePanel.tileSize*9;
        verify(mockGraphics).drawString(eq(promptCharacter), eq(expectedXPromptC) ,eq(expectedYPromptC));
    }*/


}
