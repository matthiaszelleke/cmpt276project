package mainTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.swing.JFrame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.GameState;

/**
 * Test suite for GamePanel
 * Tests: initialization, setup functions, gamethread initialization
 * IMPORTANT NOTE: unable to test paint component and repaint due to Jframe Library
 */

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
        // Create the main game window (JFrame) and set its basic properties
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// Ensure the application exits when the window is closed
        window.setResizable(false);// Prevent resizing of the window
        window.setTitle("Gold Rush Escape"); // Set the title of the window

        // Initialize the main game panel, add it to the window, and configure the window
        window.add(gp);// Add the game panel to the window
        window.pack();// Pack the window to fit the preferred size and layouts of its subcomponents
        window.setLocationRelativeTo(null);// Center the window on the screen
        window.setVisible(false); // Make the window to not visible to start the game

        // Start the game logic by initializing the game state and starting the game thread
        gp.startGameThread();// Initialize game state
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
