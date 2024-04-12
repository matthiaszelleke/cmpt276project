package EntityTest.stationaryTest;

import com.sfu.group4.Entity.stationary.Pithole;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.when;

/**
 * Test suite for Pitholes (larger punishment)
 * Uses mockito for ease of writing and better performance
 * Tests: puddle initialization
 */

public class PitholeTest {

    @Mock
    private GamePanel mockGamePanel;
    @Mock
    private ImageLoader mockImageLoader;

    @Test
    void testPuddleInitialization() {

        MockitoAnnotations.openMocks(this);

        when(mockGamePanel.getLoader()).thenReturn(mockImageLoader);

        Pithole pithole = new Pithole(mockGamePanel, 10, 10);
        Assertions.assertEquals(200, pithole.getPenalty());
    }
}
