package EntityTest.movingTest;

import com.sfu.group4.Entity.Direction;
import com.sfu.group4.Entity.Entity;
import com.sfu.group4.Entity.moving.Player;
import com.sfu.group4.Entity.moving.Thief;
import com.sfu.group4.main.CollisionChecker;
import com.sfu.group4.main.GameState;
import com.sfu.group4.main.Sound;
import com.sfu.group4.resLoader.ImageLoader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.sfu.group4.main.GamePanel;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Test suite for the Thief class
 * Uses Mockito for ease of testing and better test performance
 * Tests Thief movement logic both with and without collison with impassable tile
 * Tests thief interactions with players
 * Tests thief sprite animation updates aswell
 */

public class ThiefTest {

    @Mock
    private GamePanel mockGamePanel;
    @Mock
    private Player mockPlayer;
    @Mock
    private ImageLoader mockImageLoader;
    @Mock
    private Graphics2D mockGraphics;
    @Mock
    private BufferedImage mockImage;

    @Mock
    private Sound mockSound;

    @Mock
    CollisionChecker mockCollisionChecker;
    private List<Thief> thievesList;
    private Thief thief;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);

        when(mockGamePanel.getLoader()).thenReturn(mockImageLoader);
        when(mockImageLoader.loadImage(anyString())).thenReturn(mockImage);
        when(mockGamePanel.getCk()).thenReturn(mockCollisionChecker);
        when(mockGamePanel.getPlayer()).thenReturn(mockPlayer);

        thievesList = new ArrayList<>();
        thief = new Thief(mockGamePanel, mockPlayer, thievesList, 100, 100, 5);
    }

    @Test
    void testDirectionChangeTowardsPlayer() {
        // Set up player's position to simulate different scenarios
        when(mockPlayer.getWorldPosX()).thenReturn(120);
        when(mockPlayer.getWorldPosY()).thenReturn(100);

        // Force the thief to update its direction towards the player
        thief.positionUpdate();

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
        // Add another thief in the different position to simulate no collision
        Thief collidingThief = new Thief(mockGamePanel, mockPlayer, thievesList, 200, 100, 5);
        Assertions.assertFalse(thief.checkCollisionWithOtherThieves(),
                "Thief should not detect collision with another thief");
    }

    @Test
    void testThiefImageLoading() {
        // This test assumes getThiefImage method does not throw exception
        Assertions.assertDoesNotThrow(() -> thief.getThiefImage(),
                "Loading thief images should not throw an exception");
    }

    @Test
    void testDrawMethodCallsGraphicsDrawImageWithSprite_1() throws IOException {
        // Mock different images for spriteNum 1 and 2
        BufferedImage mockImage1 = mock(BufferedImage.class);
        BufferedImage mockImage2 = mock(BufferedImage.class);
        BufferedImage mockImage3 = mock(BufferedImage.class);
        BufferedImage mockImage4 = mock(BufferedImage.class);

        // Configure mockImageLoader to return different images based on the sprite path
        when(mockImageLoader.loadImage("/thief/up1.png")).thenReturn(mockImage1);
        when(mockImageLoader.loadImage("/thief/down1.png")).thenReturn(mockImage2);
        when(mockImageLoader.loadImage("/thief/left1.png")).thenReturn(mockImage3);
        when(mockImageLoader.loadImage("/thief/right1.png")).thenReturn(mockImage4);

        // Update thief to load images with mock loader
        thief.getThiefImage();

        // Test drawing with spriteNum = 1
        thief.setDirection(Direction.UP);
        thief.spriteNum = 1;
        thief.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage1), anyInt(), anyInt(), eq(mockGamePanel.tileSize), eq(mockGamePanel.tileSize), any());


        thief.setDirection(Direction.DOWN);
        thief.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage2), anyInt(), anyInt(), eq(mockGamePanel.tileSize), eq(mockGamePanel.tileSize), any());

        thief.setDirection(Direction.LEFT);
        thief.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage3), anyInt(), anyInt(), eq(mockGamePanel.tileSize), eq(mockGamePanel.tileSize), any());


        thief.setDirection(Direction.RIGHT);
        thief.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage4), anyInt(), anyInt(), eq(mockGamePanel.tileSize), eq(mockGamePanel.tileSize), any());
    }

    @Test
    void testDrawMethodCallsGraphicsDrawImageWithSprite_2() throws IOException {
        // Mock different images for spriteNum 2
        BufferedImage mockImage1 = mock(BufferedImage.class);
        BufferedImage mockImage2 = mock(BufferedImage.class);
        BufferedImage mockImage3 = mock(BufferedImage.class);
        BufferedImage mockImage4 = mock(BufferedImage.class);

        // Configure mockImageLoader to return different images based on the sprite path
        when(mockImageLoader.loadImage("/thief/up2.png")).thenReturn(mockImage1);
        when(mockImageLoader.loadImage("/thief/down2.png")).thenReturn(mockImage2);
        when(mockImageLoader.loadImage("/thief/left2.png")).thenReturn(mockImage3);
        when(mockImageLoader.loadImage("/thief/right2.png")).thenReturn(mockImage4);

        // Update thief to load images with mock loader
        thief.getThiefImage();

        // Test drawing with spriteNum = 2
        thief.setDirection(Direction.UP);
        thief.spriteNum = 2;
        thief.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage1), anyInt(), anyInt(), eq(mockGamePanel.tileSize), eq(mockGamePanel.tileSize), any());


        thief.setDirection(Direction.DOWN);
        thief.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage2), anyInt(), anyInt(), eq(mockGamePanel.tileSize), eq(mockGamePanel.tileSize), any());

        thief.setDirection(Direction.LEFT);
        thief.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage3), anyInt(), anyInt(), eq(mockGamePanel.tileSize), eq(mockGamePanel.tileSize), any());


        thief.setDirection(Direction.RIGHT);
        thief.draw(mockGraphics);
        verify(mockGraphics).drawImage(eq(mockImage4), anyInt(), anyInt(), eq(mockGamePanel.tileSize), eq(mockGamePanel.tileSize), any());
    }

    @Test
    void testSetPositionUpdatesThiefCoordinates() {
        int newX = 200;
        int newY = 300;
        thief.setPosition(newX, newY);

        // Assert: Verify that the thief's position is updated correctly
        assertEquals(newX, thief.getWorldPosX(), "Thief's X position should be updated to the new value");
        assertEquals(newY, thief.getWorldPosY(), "Thief's Y position should be updated to the new value");
    }

    @Test
    void testApplyDirectionToPositionMovesThiefCorrectly() {
        // Arrange
        int originalX = thief.getWorldPosX();
        int originalY = thief.getWorldPosY();
        int speed = thief.getSpeed();

        // Act & Assert - Move UP
        thief.setDirection(Direction.UP);
        thief.positionUpdate(); // Assuming update calls applyDirectionToPosition
        Assertions.assertEquals(originalY - speed, thief.getWorldPosY(), "Thief should move up by its speed amount");

        // Reset position
        thief.setPosition(originalX, originalY);

        // DOWN
        thief.setDirection(Direction.DOWN);
        thief.positionUpdate();
        Assertions.assertEquals(originalY + speed, thief.getWorldPosY(), "Thief should move down by its speed amount");

        // Reset position
        thief.setPosition(originalX, originalY);

        // LEFT
        thief.setDirection(Direction.LEFT);
        thief.positionUpdate();
        Assertions.assertEquals(originalX - speed, thief.getWorldPosX(), "Thief should move left by its speed amount");

        // Reset position
        thief.setPosition(originalX, originalY);

        // RIGHT
        thief.setDirection(Direction.RIGHT);
        thief.positionUpdate();
        Assertions.assertEquals(originalX + speed, thief.getWorldPosX(), "Thief should move right by its speed amount");
    }

    @Test
    void findAlternativeDirectionAvoidsCollision() {
        Thief spy = spy(thief);
        // Configure the mock to simulate a collision for a specific direction
        doAnswer(invocation -> {
            Entity entity = invocation.getArgument(0);
            // Simulate a collision when the entity is moving UP
            if (entity.getDirection() == Direction.UP) {
                entity.setCollisionOn(true);
            }
            return null;
        }).when(mockCollisionChecker).checkTile(any(Entity.class));

        when(spy.checkCollisionWithOtherThieves()).thenReturn(false);


        // Set the thief's direction to UP and trigger the update process
        spy.setDirection(Direction.UP);
        spy.positionUpdate(); // This should internally attempt to find an alternative direction

        // Assert that the direction is changed from UP to avoid collision
        assertNotEquals(Direction.UP, spy.getDirection(), "Thief should find an alternative direction to avoid collision.");
    }

    @Test
    void testInteract() {
        when(mockPlayer.checkCollisionWith(thief)).thenReturn(true);

        thief.interact(mockPlayer, mockSound);

        verify(mockSound).setFile(2); // Checks if the correct sound file is set
        verify(mockSound).play();     // Checks if the sound is played
        verify(mockGamePanel).setCurrent_state(GameState.END_STATE); // Verifies game state change
        verify(mockGamePanel).setThiefCaughtPlayer(true);            // Verifies the player is marked as caught
    }

    @Test
    void testShouldInteract() {
        when(mockPlayer.checkCollisionWith(thief)).thenReturn(true);
        Assertions.assertTrue(thief.shouldInteract());
    }

    @Test
    void testUpdateSpriteAnimation() {
        // Initialize spriteCount to 11 for immediate increment
        thief.setSpriteCount(11);
        thief.spriteNum = 1;

        thief.updateSpriteAnimation();

        assertEquals(0, thief.getSpriteCount(), "Sprite count should reset to 0");
        assertEquals(2, thief.spriteNum, "Sprite number should toggle to 2");

        // Call again to test toggle back
        thief.setSpriteCount(11);// Prepare for next increment
        thief.updateSpriteAnimation();
        assertEquals(1, thief.spriteNum, "Sprite number should toggle back to 1");
    }

    @Test
    void testThiefChoosesAlternativePathDueToCollision() {
        Thief testThief = spy(thief);

        // And a collision checker that simulates collision when moving directly towards the player
        doAnswer(invocation -> {
            Entity entity = invocation.getArgument(0);
            if (entity.getDirection() == Direction.RIGHT || entity.getDirection() == Direction.DOWN) {
                entity.setCollisionOn(true);
            } else {
                entity.setCollisionOn(false); // No collision for other directions to allow alternative paths
            }
            return null;
        }).when(mockCollisionChecker).checkTile(any(Entity.class));
        when(testThief.checkCollisionWithOtherThieves()).thenReturn(false);
        // Initial position
        int originalPosX = testThief.getWorldPosX();
        int originalPosY = testThief.getWorldPosY();

        // When the thief updates its position
        testThief.positionUpdate();

        //assert that the thief has not moved RIGHT or DOWN, which were the collision directions
        assertFalse(
                testThief.getWorldPosX() > originalPosX && testThief.getWorldPosY() > originalPosY,
                "Thief should not have moved RIGHT or DOWN due to simulated collision."
        );
    }

    @Test
    void testFindAlternativeDirection(){
        Thief spy = spy(thief);
        spy.setDirection(Direction.RIGHT);
        setupCollision(Direction.RIGHT, true);
        setupCollision(Direction.UP, false);
        setupCollision(Direction.LEFT, false);
        setupCollision(Direction.DOWN, false);
        when(spy.checkCollisionWithOtherThieves()).thenReturn(false);

        Direction result = spy.findAlternativeDirection();

        assertNotNull(result);

    }
    private void setupCollision(Direction direction, boolean hasCollision) {
        doAnswer(invocation -> {
            Entity entity = invocation.getArgument(0);
            if (entity.getDirection() == direction) {
                entity.setCollisionOn(hasCollision);
            }
            return null;
        }).when(mockCollisionChecker).checkTile(any(Entity.class));
    }
}
