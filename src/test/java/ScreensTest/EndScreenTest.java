package ScreensTest;

import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.stationary.Reward;
import com.sfu.group4.Screens.*;
import com.sfu.group4.main.EntityManager;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.main.Statistic;
import com.sfu.group4.main.Timer;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;

/**
 * Test Suite for EndScreen
 * Tests for correct end screen depending on termination state.
 * Also tests for loading scores from csv file
 */

public class EndScreenTest {
    @Mock
    private GamePanel gamePanel;
    @Mock
    private Graphics2D g2d;
    @Mock
    private EntityManager entityManager;
    @Mock
    private FontMetrics fontMetrics;
    @Mock
    Rectangle2D rectangle;
    @Mock
    List<Reward> rewards;
    @Mock
    Player player;
    @Mock
    Timer timer;
    
    DecimalFormat dFormat = new DecimalFormat("#0.00");
    private EndScreen endScreen;

    @SuppressWarnings("unchecked")
    @BeforeEach
    public void setUp() {

        gamePanel = mock(GamePanel.class);
        g2d = mock(Graphics2D.class);   
        entityManager = mock(EntityManager.class);
        rewards = mock(List.class);
        fontMetrics = mock(FontMetrics.class);
        rectangle = mock(Rectangle2D.class);
        player = mock(Player.class);
        timer = mock(Timer.class);

        //set up mocking environment
        when(g2d.getFontMetrics()).thenReturn(fontMetrics);
        when(fontMetrics.getStringBounds(any(), any())).thenReturn(rectangle);
        when(rectangle.getWidth()).thenReturn(10.0);
        when(rectangle.getHeight()).thenReturn(10.0);
        when(rectangle.getX()).thenReturn(10.0);
        when(rectangle.getY()).thenReturn(10.0);
        when(rectangle.getBounds()).thenReturn(new Rectangle());
        when(g2d.getFontMetrics()).thenReturn(fontMetrics);
        when(gamePanel.getEntityManager()).thenReturn(entityManager);
        when(entityManager.getRewards()).thenReturn(rewards);
        when(gamePanel.getPlayer()).thenReturn(player); 
        gamePanel.timer = timer;
        when (timer.getPlayTime()).thenReturn(100.0); 
        timer.dFormat = dFormat;


        
        endScreen = new EndScreen(gamePanel, g2d);
        

    }

    @Test
    public void testDrawEndScreen1() {
        //draw game lost of the eneimes caught the player
        when(rewards.size()).thenReturn(18);  // 18 rewards left
        when(player.getScore()).thenReturn(300);   // player score is 300
        when(gamePanel.getThiefCaughtPlayer()).thenReturn(true); // theif caught the player
        endScreen.draw();
    
    }

    @Test
    public void testDrawEndScreen2() {
        //draw game lost of the player score is less than 0
        when(rewards.size()).thenReturn(18);  // 18 rewards left
        when(player.getScore()).thenReturn(-300);   // player score is -300
        when(gamePanel.getThiefCaughtPlayer()).thenReturn(false); // theif did not caught the player
        endScreen.draw();
    
    }

    @Test
    public void testDrawEndScreen3() {
        //draw game won
        when(rewards.size()).thenReturn(0);  // 0 rewards left
        when(player.getScore()).thenReturn(300);   // player score is 300
        when(gamePanel.getThiefCaughtPlayer()).thenReturn(false); // theif did not caught the player
        gamePanel.mostRecentStatistics = new ArrayList<Statistic>();
        endScreen.draw();
    
    }

    @Test
    public void testDrawEndScreen4() {
        //draw game won, with previous statistics
        when(rewards.size()).thenReturn(0);  // 0 rewards left
        when(player.getScore()).thenReturn(300);   // player score is 300
        when(gamePanel.getThiefCaughtPlayer()).thenReturn(false); // theif did not caught the player
        gamePanel.mostRecentStatistics = new ArrayList<Statistic>();
        Statistic stat = new Statistic(300, 100.0);
        gamePanel.mostRecentStatistics.add(stat);
        endScreen.draw();
    
    }

    @Test
    public void testDrawEndScreen5() {
        //draw game won, with previous statistics
        when(rewards.size()).thenReturn(0);  // 0 rewards left
        when(player.getScore()).thenReturn(300);   // player score is 300
        when(gamePanel.getThiefCaughtPlayer()).thenReturn(false); // theif did not caught the player
        gamePanel.maxNumOfStatistics = 5;

        gamePanel.mostRecentStatistics = new ArrayList<Statistic>();
        Statistic stat = new Statistic(300, 100.0);
        gamePanel.mostRecentStatistics.add(stat);
        Statistic stat2 = new Statistic(400, 90.0);
        gamePanel.mostRecentStatistics.add(stat2);
        endScreen.draw();
    
    }


    
   

}
