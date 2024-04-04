import com.sfu.group4.Entity.Direction;
import com.sfu.group4.Entity.Entity;
import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.moving.Thief;
import com.sfu.group4.main.CollisionChecker;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.sfu.group4.main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class ThiefTest {

    private Thief thief;
    private GamePanel mockGamePanel;
    private Player mockPlayer;
    private List<Thief> thievesList;


    @BeforeEach
    void setUp() {
        mockGamePanel = mock(GamePanel.class);
        CollisionChecker mockCollisionChecker = mock(CollisionChecker.class);
        mockPlayer = mock(Player.class);
        thievesList = new ArrayList<>();


        // Ensure when the CollisionChecker is accessed, the mock is returned
        when(mockGamePanel.getCk()).thenReturn(mockCollisionChecker);

        // Mock any methods on mockCollisionChecker if needed
        doNothing().when(mockCollisionChecker).checkTile(any(Entity.class));

        thief = new Thief(mockGamePanel, mockPlayer, thievesList, 100, 100, 5);
    }

    @Test
    void testDirectionChangeTowardsPlayer() {
        // Set up player's position to simulate different scenarios
        when(mockPlayer.getWorldPosX()).thenReturn(120);
        when(mockPlayer.getWorldPosY()).thenReturn(100);

        // Force the thief to update its direction towards the player
        thief.update();

        // Verify the thief's new direction is towards the player
        Assertions.assertEquals(Direction.RIGHT, thief.getDirection(),
                "Thief should move RIGHT towards the player");
    }

    @Test
    void testCollisionWithOtherThieves() {
        // Add another thief in the same position to simulate collision
        Thief collidingThief = new Thief(mockGamePanel, mockPlayer, thievesList, 100, 100, 5);
        Assertions.assertTrue(thief.checkCollisionWithOtherThieves(),
                "Thief should detect collision with another thief");
    }
    @Test
    void testNoCollisionWithOtherThieves() {
        // Add another thief in the same position to simulate collision
        Thief collidingThief = new Thief(mockGamePanel, mockPlayer, thievesList, 200, 100, 5);
        Assertions.assertFalse(thief.checkCollisionWithOtherThieves(),
                "Thief should not detect collision with another thief");
    }

}
