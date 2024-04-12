package mainTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.sfu.group4.main.Sound;

/**
 * Test suite for Sound
 * Tests: basic functions of Sound class and Sound array
 */
public class SoundTest {

    Sound sound;

    @BeforeEach
    void setUp() throws Exception {
        sound = new Sound();
    }

    @Test
    void testSetFile() {
        // test if the setFile method is working
        sound.setFile(0);
    }

    @Test
    void testSetFileOutOfBounds() {
        // test if the setFile method is working when the index is out of bounds
        sound.setFile(10);
    }

    @Test
    void testSetFileNegative() {
        // test if the setFile method is working when the index is negative
        sound.setFile(-1);
    }
    
    @Test
    void testPlayAndStop() throws InterruptedException{
        //select a sound file to play
        sound.setFile(0);
        // test if the play method is working
        sound.play();
        //pause for 1 second
        Thread.sleep(1000);
        // test if the stop method is working
        sound.stop();
    }

    @Test
    void testLoop() throws InterruptedException{
        //select a sound file to play
        sound.setFile(1);
        // test if the loop method is working
        Thread.sleep(1000);
        sound.loop();
    }
    
}
