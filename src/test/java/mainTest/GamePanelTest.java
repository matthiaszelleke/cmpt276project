package mainTest;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.GameState;

public class GamePanelTest {

    GamePanel gp;


    @BeforeEach
    void setUp() throws Exception{
        gp = new GamePanel();
    }

    @Test
    void testGamePanel() {
        //test if the game panel is not null
        assert(gp != null);
    }

    @Test
    void testGamePanelStartGameThread() {
        //test if the game panel is not null
        gp.startGameThread();
        assert(gp.gameThread != null);
    }

    @Test
    void testGamePanelSetupGame() {
        //test if the game panel is not null
        gp.setupGame();
        assert(gp.getCurrent_state() == GameState.TITLE_STATE);
    }

    @Test
    void testGamePanelResetGame() {
        //test if the game panel is not null
        gp.resetGame();
        assertTrue(gp.getEntityManager().getEntities().size() == 40);
    }

    @Test
    void testGamePanelRun() {
        //test if the game panel is not null
        gp.run();
        gp.startGameThread();
        assertTrue(gp.gameThread != null);
    }

    @Test
    void testGamePanelUpdate() {
        gp.update();
    }



}
