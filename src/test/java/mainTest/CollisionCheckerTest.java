package mainTest;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import com.sfu.group4.Entity.Direction;
import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.moving.Thief;
import com.sfu.group4.main.CollisionChecker;
import com.sfu.group4.main.GamePanel;
import com.sfu.group4.tile.tilemanager;
import com.sfu.group4.tile.tile;

/** 
 * Test suite for Collision Checker
 * Tests: Checktile function for player in every direction where tile.collsion = true
 */

public class CollisionCheckerTest {
    CollisionChecker cc;
    @Mock
    GamePanel gp;
    @Mock
    Player player;  
    @Mock
    Thief thief;
    @Mock
    tilemanager tileM;
    @Mock
    int[][] mapTileNumber;
    @Mock
    tile tile1;
    @Mock
    tile tile2;
    @Mock
    boolean collision;
    @Mock
    int tileNum1;
    @Mock
    int tileNum2;
    @Mock
    int leftWorldX;
    @Mock
    int topWorldY;
    @Mock
    int rightWorldX;
    @Mock
    int botWorldY;

    @BeforeEach
    void setUp() throws Exception {
        gp = mock(GamePanel.class);
        player = mock(Player.class);
        tileM = mock(tilemanager.class);
        tile1 = new tile(new BufferedImage(8, 8, 8), true);

        tile2 = new tile(new BufferedImage(8, 8, 8), true);
        tile[] tiles = new tile[9];
        for (int i = 0; i < tiles.length; i++) {
            tiles[i] = mock(tile.class);
        }

        cc = new CollisionChecker(gp);
        mapTileNumber = new int[gp.maxWorldCol][gp.maxWorldRow];

        when(player.getWorldPosX()).thenReturn(48);
        when(player.getWorldPosY()).thenReturn(48);
        when(player.getSolidArea()).thenReturn(new Rectangle(9, 16, 32, 32));
        when(player.getWorldPosY()).thenReturn(200);

        gp.tileM = tileM;
        gp.tileM.tile = tiles;
        gp.tileM.mapTileNumber = mapTileNumber;


        when(player.getDirection()).thenReturn(Direction.LEFT);
        when(player.getSpeed()).thenReturn(4);
    }

    @Test
    void testCheckTileForPlayer() {
        when(player.getDirection()).thenReturn(Direction.LEFT);
        when(player.getSpeed()).thenReturn(4);
        leftWorldX = player.getWorldPosX() + player.getSolidArea().x;
        rightWorldX = player.getWorldPosX() + player.getSolidArea().x + player.getSolidArea().width;
        topWorldY = player.getWorldPosY() + player.getSolidArea().y;
        botWorldY = player.getWorldPosY() + player.getSolidArea().x + player.getSolidArea().height;

        int leftWorldXCol = leftWorldX/gp.tileSize;
        int rightWorldXCol = rightWorldX/gp.tileSize;
        int topWorldYRow = topWorldY/gp.tileSize;
        int botWorldYRow = botWorldY/gp.tileSize;

        tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][topWorldYRow];
        tileNum2 = gp.tileM.mapTileNumber[leftWorldXCol][botWorldYRow];
        gp.tileM.tile[tileNum1] = tile1;
        gp.tileM.tile[tileNum2] = tile2;
    

        collision = true;
        cc.checkTile(player);
        verify(player).setCollisionOn(eq(true));
    }

    @Test
    void testCheckTileForPlayer1() {
        when(player.getDirection()).thenReturn(Direction.RIGHT);
        when(player.getSpeed()).thenReturn(4);
        leftWorldX = player.getWorldPosX() + player.getSolidArea().x;
        rightWorldX = player.getWorldPosX() + player.getSolidArea().x + player.getSolidArea().width;
        topWorldY = player.getWorldPosY() + player.getSolidArea().y;
        botWorldY = player.getWorldPosY() + player.getSolidArea().x + player.getSolidArea().height;

        int leftWorldXCol = leftWorldX/gp.tileSize;
        int rightWorldXCol = rightWorldX/gp.tileSize;
        int topWorldYRow = topWorldY/gp.tileSize;
        int botWorldYRow = botWorldY/gp.tileSize;

        tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][topWorldYRow];
        tileNum2 = gp.tileM.mapTileNumber[leftWorldXCol][botWorldYRow];
        gp.tileM.tile[tileNum1] = tile1;
        gp.tileM.tile[tileNum2] = tile2;
    

        collision = true;
        cc.checkTile(player);
        verify(player).setCollisionOn(eq(true));
    }

    @Test
    void testCheckTileForPlayer2() {
        when(player.getDirection()).thenReturn(Direction.UP);
        when(player.getSpeed()).thenReturn(4);
        leftWorldX = player.getWorldPosX() + player.getSolidArea().x;
        rightWorldX = player.getWorldPosX() + player.getSolidArea().x + player.getSolidArea().width;
        topWorldY = player.getWorldPosY() + player.getSolidArea().y;
        botWorldY = player.getWorldPosY() + player.getSolidArea().x + player.getSolidArea().height;

        int leftWorldXCol = leftWorldX/gp.tileSize;
        int rightWorldXCol = rightWorldX/gp.tileSize;
        int topWorldYRow = topWorldY/gp.tileSize;
        int botWorldYRow = botWorldY/gp.tileSize;

        tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][topWorldYRow];
        tileNum2 = gp.tileM.mapTileNumber[leftWorldXCol][botWorldYRow];
        gp.tileM.tile[tileNum1] = tile1;
        gp.tileM.tile[tileNum2] = tile2;
    

        collision = true;
        cc.checkTile(player);
        verify(player).setCollisionOn(eq(true));
    }

    @Test
    void testCheckTileForPlayer3() {
        when(player.getDirection()).thenReturn(Direction.DOWN);
        when(player.getSpeed()).thenReturn(4);
        leftWorldX = player.getWorldPosX() + player.getSolidArea().x;
        rightWorldX = player.getWorldPosX() + player.getSolidArea().x + player.getSolidArea().width;
        topWorldY = player.getWorldPosY() + player.getSolidArea().y;
        botWorldY = player.getWorldPosY() + player.getSolidArea().x + player.getSolidArea().height;

        int leftWorldXCol = leftWorldX/gp.tileSize;
        int rightWorldXCol = rightWorldX/gp.tileSize;
        int topWorldYRow = topWorldY/gp.tileSize;
        int botWorldYRow = botWorldY/gp.tileSize;

        tileNum1 = gp.tileM.mapTileNumber[leftWorldXCol][topWorldYRow];
        tileNum2 = gp.tileM.mapTileNumber[leftWorldXCol][botWorldYRow];
        gp.tileM.tile[tileNum1] = tile1;
        gp.tileM.tile[tileNum2] = tile2;
    

        collision = true;
        cc.checkTile(player);
        verify(player).setCollisionOn(eq(true));
    }
    
}

