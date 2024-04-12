package mainTest;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import com.sfu.group4.Entity.Entity;
import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.GoldCoin;
import com.sfu.group4.Entity.stationary.Interacts;
import com.sfu.group4.main.EntityManager;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.resLoader.ImageLoader;

/**
 * Test suire for EntityManager
 * Tests: Setters and Getters, Entity Initializaition, Entity List Functions, Entity Drawing, Entity Updates
 */

public class EntityManagerTest {
    
    @Mock
    GamePanel gp;

    EntityManager em;

    @BeforeEach
    void setUp() throws Exception {
        gp = mock(GamePanel.class);
        em = new EntityManager(gp);
        when(gp.getLoader()).thenReturn(mock(ImageLoader.class));

    }

    @Test
    void testAddEntity() {
        // test if the addEntity method is working
        em.addEntity(mock(Entity.class));

        //check if the entity is added
        assertTrue(em.getEntities().size() == 1);

    }

    @Test
    void testResetEntity() {
        // test if the removeEntity method is working
        Entity e = mock(Entity.class);
        em.addEntity(e);
        em.resetEntities();

        //check if the entity is removed
        assertTrue(em.getEntities().size() == 0);
    }

    @Test
    void testDrawEntities() {
        // test if the drawEntities method is working
        Entity e = mock(Entity.class);
        when (e.shouldDraw()).thenReturn(true);
        em.addEntity(e);
        em.drawEntities(mock(java.awt.Graphics2D.class));
    }

    @Test
    void testUpdateEntities() {
        // test if the updateEntities method is working
        Entity e = mock(GoldCoin.class);
        Entity e2 = mock(Player.class);
        //is gold coin instance of Interacts
        assertTrue(e instanceof Interacts);
        //is player instance of Moves
        assertTrue(e2 instanceof Player);

        when (e.shouldInteract()).thenReturn(true);
        em.addEntity(e);
        em.addEntity(e2);
        em.updateEntities();
    }

    @Test
    void testGetRewards() {
        // test if the getRewards method is working
        Entity e = mock(GoldCoin.class);
        when(((GoldCoin) e).isCollected()).thenReturn(false);
        em.addEntity(e);
        assertTrue(em.getRewards().size() == 1);
    }

    @Test
    void testRemoveRewards() {
        // test if the removeRewards method is working
        Entity e = mock(GoldCoin.class);
        when(((GoldCoin) e).isCollected()).thenReturn(true);
        em.addEntity(e);
        em.removeRewards();
        assertTrue(em.getRewards().size() == 0);
    }
    

    
}
