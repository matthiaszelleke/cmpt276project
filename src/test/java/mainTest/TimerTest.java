package mainTest;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.awt.Graphics2D;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.Timer;
import com.sfu.group4.main.GameState;

/**
 * Test suite for Timer
 * Tests: Basic timer functionality, Timer functionality in different game states, Getter
 */

public class TimerTest {

    @Mock
    GamePanel gp;
    @Mock
    Graphics2D g2;

    Timer timer;

    @BeforeEach
    void setUp() throws Exception {
        MockitoAnnotations.openMocks(this);
        gp = mock(GamePanel.class);
        g2 = mock(Graphics2D.class);
        timer = new Timer(gp);
    }


    @Test
    void testDrawPlayState() {
        // test if the draw method is working when the game is in play state
        when(gp.getCurrent_state()).thenReturn(GameState.PLAY_STATE);
        timer.draw(g2);

        //check if the playTime is increasing
        assertTrue(timer.getPlayTime() > 0);

    }

    @Test
    void testDrawNonPlayState() {
        // test if the draw method is working when the game is not in play state
        when(gp.getCurrent_state()).thenReturn(GameState.PAUSE_STATE);
        timer.draw(g2);

        //check if the playTime is not increasing
        assertTrue(timer.getPlayTime() == 0);
    }

    @Test
    void testGetPlayTime() {
        // test if the getPlayTime method is working
        assertTrue(timer.getPlayTime() == 0);
    }

    
}
