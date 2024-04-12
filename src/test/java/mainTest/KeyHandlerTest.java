package mainTest;

import com.sfu.group4.Screens.TitleScreen;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.GameState;
import com.sfu.group4.main.KeyHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.mockito.Mockito.*;
import org.mockito.MockitoAnnotations;
import java.awt.event.KeyEvent;

/**
 * Test suite for KeyHandler
 * Tests: Initialization, Key input in play state, Key input in start state, Key input in end state, Key input in pause state
 */

public class KeyHandlerTest {

    @Mock
    private GamePanel mockGamePanel;

    @Mock
    private TitleScreen mockTitleScreen;

    private KeyHandler keyHandler;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        keyHandler = new KeyHandler(mockGamePanel);

        when(mockGamePanel.getTitleScreen()).thenReturn(mockTitleScreen);
        // Assuming the default selected command is "START"
        when(mockTitleScreen.getCommandNum()).thenReturn(0);

        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.TITLE_STATE);
    }

    @Test
    public void testKeyPressUp() {
        KeyEvent upEvent = new KeyEvent(mockGamePanel, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_W, 'W');
        keyHandler.keyPressed(upEvent);
        Assertions.assertTrue(keyHandler.upPressed);
    }

    @Test
    public void testKeyPressDown() {
        KeyEvent downEvent = new KeyEvent(mockGamePanel, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_S, 'S');
        keyHandler.keyPressed(downEvent);
        Assertions.assertTrue(keyHandler.downPressed);
    }

    @Test
    public void testKeyPressLeft() {
        KeyEvent leftEvent = new KeyEvent(mockGamePanel, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_A, 'A');
        keyHandler.keyPressed(leftEvent);
        Assertions.assertTrue(keyHandler.leftPressed);
    }

    @Test
    public void testKeyPressRight() {
        KeyEvent rightEvent = new KeyEvent(mockGamePanel, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_D, 'D');
        keyHandler.keyPressed(rightEvent);
        Assertions.assertTrue(keyHandler.rightPressed);
    }

    @Test
    public void testGameTransitionFromTitleToPlay() {
        // Set the initial game state to TITLE_STATE
        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.TITLE_STATE);

        // Simulate pressing ENTER in the TITLE_STATE
        KeyEvent enterEvent = new KeyEvent(mockGamePanel, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_ENTER, '\n');
        keyHandler.keyPressed(enterEvent);

        // Assuming the "START" command (commandNum = 0) is selected
        when(mockGamePanel.getTitleScreen().getCommandNum()).thenReturn(0);

        // Verify that the game state transition logic is triggered
        verify(mockGamePanel).setCurrent_state(GameState.PLAY_STATE);
    }

//    @Test
//    public void testGameTransitionFromTitleToQuit() {
//        // Set the initial game state to TITLE_STATE
//        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.TITLE_STATE);
//
//        // Simulate pressing ENTER in the TITLE_STATE
//        KeyEvent enterEvent = new KeyEvent(mockGamePanel, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_ENTER, '\n');
//        keyHandler.keyPressed(enterEvent);
//
//        // Assuming the "START" command (commandNum = 0) is selected
//        when(mockGamePanel.getTitleScreen().getCommandNum()).thenReturn(1);
//
//        // Verify that the game state transition logic is triggered
//        verify(mockGamePanel).setCurrent_state(GameState.END_STATE);
//    }

    @Test
    public void testGameTransitionFromPlayToPause() {
        // Set the initial game state to PLAY_STATE
        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.PLAY_STATE);

        // Simulate pressing 'P' in the PLAY_STATE
        KeyEvent playEvent = new KeyEvent(mockGamePanel, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_P, 'P');
        keyHandler.keyPressed(playEvent);

        // Verify that the game state transition logic is triggered
        verify(mockGamePanel).setCurrent_state(GameState.PAUSE_STATE);
    }

    @Test
    public void testGameTransitionFromPauseToPlay() {
        // Set the initial game state to PAUSE_STATE
        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.PAUSE_STATE);

        // Simulate pressing 'P' in the PAUSE_STATE
        KeyEvent event = new KeyEvent(mockGamePanel, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_P, 'P');
        keyHandler.keyPressed(event);

        // Verify that the game state transition logic is triggered
        verify(mockGamePanel).setCurrent_state(GameState.PLAY_STATE);
    }

    @Test
    public void testGameTransitionOnReset() {
        // Set the initial game state to END_STATE
        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.END_STATE);

        // Simulate pressing ENTER in the END_STATE
        KeyEvent enterEvent = new KeyEvent(mockGamePanel, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, KeyEvent.VK_ENTER, '\n');
        keyHandler.keyPressed(enterEvent);

        // Verify that the game state transition logic is triggered
        verify(mockGamePanel).setCurrent_state(GameState.TITLE_STATE);
    }

    @Test
    public void testKeyReleasedUP() {

        // Set the initial game state to TITLE_STATE
        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.PLAY_STATE);

        // Simulate pressing ENTER in the TITLE_STATE
        KeyEvent e = new KeyEvent(mockGamePanel, KeyEvent.KEY_RELEASED, System.currentTimeMillis(), 0, KeyEvent.VK_W, 'W');
        keyHandler.keyReleased(e);

        Assertions.assertFalse(keyHandler.upPressed);
    }
    @Test
    public void testKeyReleasedDown() {

        // Set the initial game state to TITLE_STATE
        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.PLAY_STATE);

        // Simulate pressing ENTER in the TITLE_STATE
        KeyEvent e = new KeyEvent(mockGamePanel, KeyEvent.KEY_RELEASED, System.currentTimeMillis(), 0, KeyEvent.VK_S, 'S');
        keyHandler.keyReleased(e);

        Assertions.assertFalse(keyHandler.downPressed);
    }
    @Test
    public void testKeyReleasedLeft() {

        // Set the initial game state to TITLE_STATE
        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.PLAY_STATE);

        // Simulate pressing ENTER in the TITLE_STATE
        KeyEvent e = new KeyEvent(mockGamePanel, KeyEvent.KEY_RELEASED, System.currentTimeMillis(), 0, KeyEvent.VK_A, 'A');
        keyHandler.keyReleased(e);

        Assertions.assertFalse(keyHandler.leftPressed);
    }
    @Test
    public void testKeyReleasedRight() {

        // Set the initial game state to TITLE_STATE
        when(mockGamePanel.getCurrent_state()).thenReturn(GameState.PLAY_STATE);

        // Simulate pressing ENTER in the TITLE_STATE
        KeyEvent e = new KeyEvent(mockGamePanel, KeyEvent.KEY_RELEASED, System.currentTimeMillis(), 0, KeyEvent.VK_D, 'D');
        keyHandler.keyReleased(e);

        Assertions.assertFalse(keyHandler.rightPressed);
    }

}
