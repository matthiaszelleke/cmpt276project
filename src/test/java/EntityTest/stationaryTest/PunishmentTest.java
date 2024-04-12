package EntityTest.stationaryTest;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.Punishment;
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
 * Abstract test suite for any punishment (puddles and pitholes)
 * Tests: Player interactions and drawing conditions.
 */

public class PunishmentTest {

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

    Punishment punishment;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(mockPlayer.getWorldPosX()).thenReturn(10);
        when(mockPlayer.getWorldPosY()).thenReturn(10);
        when(mockGamePanel.getLoader()).thenReturn(mockImageLoader);
        when(mockGamePanel.getPlayer()).thenReturn(mockPlayer);
        punishment = new Punishment(mockGamePanel, 100, 100, "/path/to/image");
        punishment.up1 = mockImage;
    }
    @Test
    void testPunishmentInteractionAppliesPenalty() {
        punishment.setPenalty(50);
        when(mockPlayer.checkCollisionWith(punishment)).thenReturn(true);

        punishment.interact(mockPlayer, mockSound);

        verify(mockPlayer).setScore(anyInt());
        verify(mockSound).play();
        assertTrue(punishment.isPunishmentApplied());
    }
    @Test
    void testShouldDrawWhenNotApplied() {
        // Set up the condition where punishment has not been applied yet
        punishment.setPunishmentApplied(false);

        // Expect shouldDraw to return true
        assertTrue(punishment.shouldDraw(), "Punishment should be drawable when not applied.");
    }

    @Test
    void testShouldNotDrawWhenApplied() {
        // Set up the condition where punishment has been applied
        punishment.setPunishmentApplied(true);

        // Expect shouldDraw to return false
        assertFalse(punishment.shouldDraw(), "Punishment should not be drawable when already applied.");
    }

    @Test
    void shouldInteractWhenNotAppliedAndColliding() {
        // Set up conditions where punishment has not been applied and player is colliding
        punishment.setPunishmentApplied(false);
        when(mockPlayer.checkCollisionWith(punishment)).thenReturn(true);

        // Expect shouldInteract to return true
        assertTrue(punishment.shouldInteract(), "Punishment should interact when not applied and colliding.");
    }

    @Test
    void shouldNotInteractWhenApplied() {
        // Set up conditions where punishment has been applied
        punishment.setPunishmentApplied(true);
        when(mockPlayer.checkCollisionWith(punishment)).thenReturn(true);

        // Expect shouldInteract to return false
        assertFalse(punishment.shouldInteract(), "Punishment should not interact when already applied.");
    }
    @Test
    void shouldNotInteractWhenNotColliding() {
        // Set up conditions where punishment has not been applied but player is not colliding
        punishment.setPunishmentApplied(false);
        when(mockPlayer.checkCollisionWith(punishment)).thenReturn(false);

        // Expect shouldInteract to return false
        assertFalse(punishment.shouldInteract(), "Punishment should not interact when not colliding.");
    }
    @Test
    void drawWithinVisibleArea() {
        // Set player position to make punishment visible on the screen
        when(mockPlayer.getWorldPosX()).thenReturn(50); // Player is to the left of punishment
        when(mockPlayer.getWorldPosY()).thenReturn(50); // Player is above the punishment
        when(mockPlayer.getScreenX()).thenReturn(400); // Assume player is centered on the screen X
        when(mockPlayer.getScreenY()).thenReturn(300); // Assume player is centered on the screen Y

        punishment.draw(mockGraphics);

        // Verify drawImage was called with expected screen positions // tileSize = 48
        verify(mockGraphics).drawImage(eq(mockImage), anyInt(), anyInt(), eq(48), eq(48), isNull());
    }

    @Test
    void drawOutsideVisibleArea() {
        // Set player position to place punishment outside of visible screen area
        when(mockPlayer.getWorldPosX()).thenReturn(1000); // Far to the right of punishment
        when(mockPlayer.getWorldPosY()).thenReturn(1000); // Far below the punishment
        when(mockPlayer.getScreenX()).thenReturn(400); // Assume player is centered on the screen X
        when(mockPlayer.getScreenY()).thenReturn(300); // Assume player is centered on the screen Y

        punishment.draw(mockGraphics);

        // Verify drawImage was never called
        verify(mockGraphics, never()).drawImage(any(), anyInt(), anyInt(), anyInt(), anyInt(), any());
    }



}
