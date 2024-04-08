package mainTest;

import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.main.CollisionChecker;
import com.sfu.group4.main.GamePanel;

public class CollisionCheckerTest {
    CollisionChecker cc;
    @Mock
    GamePanel gp;
    @Mock
    Player player;  

    @BeforeEach
    void setUp() throws Exception {
        gp = mock(GamePanel.class);
        player = mock(Player.class);
        cc = new CollisionChecker(gp);
    }

    @Test
    void testCheckPlayerCollision() {
        // test if the checkPlayerCollision method is working
    
    }
    
}
