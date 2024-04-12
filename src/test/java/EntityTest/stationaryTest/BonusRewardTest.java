package EntityTest.stationaryTest;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.BonusReward;
import com.sfu.group4.Entity.stationary.BonusRewardData;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.Sound;
import com.sfu.group4.resLoader.ImageLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.awt.*;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Suite for Bonus Rewards spawning/despawning property
 */

public class BonusRewardTest {
    @Mock
    private GamePanel mockGamePanel;
    @Mock
    private Player mockPlayer;
    @Mock
    private Sound mockSound;
    @Mock
    private ImageLoader mockImageLoader;
    @Mock
    private Graphics2D mockGraphics;
    @Mock
    private BufferedImage mockImage;

    BonusReward bonusReward;

    
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(mockPlayer.getWorldPosX()).thenReturn(100);
        when(mockPlayer.getWorldPosY()).thenReturn(100);
        when(mockGamePanel.getLoader()).thenReturn(mockImageLoader);
        when(mockGamePanel.getPlayer()).thenReturn(mockPlayer);
        BonusRewardData data = new BonusRewardData(100, 100, 0, 8);
        bonusReward = new BonusReward(mockGamePanel, data, "/path/to/image"); //make a bouns reward that spawn at 0 sec and despwan at 8 sec
        bonusReward.up1 = mockImage;

    }


    @Test
    void testBonusRewardSetAndGetSpawnTime() {
        bonusReward.setSpawntime(5);
        assertEquals(5, bonusReward.getSpawntime());
    }


  
    @Test
    void testBonusRewardSetAndGetDespawnTime() {
        bonusReward.setDespawntime(10);
        assertEquals(10, bonusReward.getDespawntime());
    }

    @Test
    void testBonusRewardIsSpawned() {
        assertTrue(bonusReward.isSpawned(7)); //test if the bonus reward is spawned at 4 sec

    }







    
}
