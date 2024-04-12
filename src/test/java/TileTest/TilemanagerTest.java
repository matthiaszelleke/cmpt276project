package TileTest;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.awt.Graphics2D;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.main.EntityManager;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;
import com.sfu.group4.tile.tilemanager;
import com.sfu.group4.resLoader.FileImageLoader;

/**
 * Test suite for TileManager
 * Tests: tile drawing, tile loading from img files
 */

public class TilemanagerTest {

    @Mock
    tilemanager tm;
    @Mock
    GamePanel gp;
    @Mock
    EntityManager em;
    @Mock
    ImageLoader loader;
    @Mock
    Graphics2D g2;
    @Mock
    Player player;
    @BeforeEach
    void setUp() throws Exception{
        MockitoAnnotations.openMocks(this);

        gp = mock(GamePanel.class);
        loader = new FileImageLoader();
        player = mock(Player.class);
        when(gp.getLoader()).thenReturn(loader);
        when(gp.getEntityManager()).thenReturn(em);
        when(gp.getPlayer()).thenReturn(player);
        tm = new tilemanager(gp);

    }


    @Test
    void testGetTileImage() {


        //now tile[] shouold have 9 elements
        assertTrue(tm.tile.length == 9);

    }

    @Test
    void checkTileAreNotNull() throws Exception{

        //check if all the tiles are not null
        for(int i = 0; i < tm.tile.length; i++){
            assertTrue(tm.tile[i] != null);
        }
    }

    @Test
    void testDraw() {
        //test if the draw method is working
        tm.draw(g2);
    }



    
}
