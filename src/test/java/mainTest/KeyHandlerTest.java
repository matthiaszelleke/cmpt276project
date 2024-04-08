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

}
