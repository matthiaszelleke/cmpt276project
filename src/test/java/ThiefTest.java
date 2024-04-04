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


}
