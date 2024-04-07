package EntityTest.stationaryTest;

import com.sfu.group4.Entity.stationary.Puddle;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.when;

public class PuddleTest {

    @Mock
    private GamePanel mockGamePanel;
    @Mock
    private ImageLoader mockImageLoader;

    @Test
    void testPuddleInitialization() {

        MockitoAnnotations.openMocks(this);

        when(mockGamePanel.getLoader()).thenReturn(mockImageLoader);

        Puddle puddle = new Puddle(mockGamePanel, 10, 10);
        Assertions.assertEquals(100, puddle.getPenalty());
    }
}
