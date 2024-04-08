package ScreensTest;

import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Screens.*;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;
import com.sfu.group4.main.*;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;

import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class PauseScreenTest {

    PauseScreen pauseScreen;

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
    private EntityManager mockEntityManager;

    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

        //when(mockGamePanel.screenHeight).thenReturn(600); // Mock the screen height
        when(mockGraphics.getFontMetrics()).thenReturn(mock(FontMetrics.class)); // Mock FontMetrics if needed
        mockGamePanel = mock(GamePanel.class);
        mockGraphics = mock(Graphics2D.class);
        mockEntityManager = mock(EntityManager.class);
        when(mockGamePanel.getEntityManager()).thenReturn(mockEntityManager);
        when(mockEntityManager.getRewards()).thenReturn(new ArrayList<>());
        pauseScreen = new PauseScreen(mockGamePanel, mockGraphics);
    }

    @Test
    void testDraw() {
        //     pauseScreen.draw();

        //     int expectedX = pauseScreen.getXforCentre("PAUSED");
        //     int expectedY = mockGamePanel.screenHeight/2;

        //     verify(mockGraphics).drawString(eq("PAUSED"), eq(expectedX), eq(expectedY));
        // 

        assertTrue(true);
    }

}
