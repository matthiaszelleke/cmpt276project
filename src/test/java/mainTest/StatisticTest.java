package mainTest;
import com.sfu.group4.main.Statistic;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for Statistic
 * Tests: Setters and Getters for Statistic, Different values and scores (valid and invalid)
 */

public class StatisticTest {

    Statistic statistic;

    @BeforeEach
    void setup() {
        statistic = new Statistic();
    }

    @Test
    void testGetScore1() {
        statistic = new Statistic(500, 20.5);
        int resultScore = statistic.getScore();
        assertEquals(500, resultScore);
    }

    @Test
    void testGetScore2() {
        statistic = new Statistic(-800, 28.98);
        int resultScore = statistic.getScore();
        assertEquals(-800, resultScore);
    }

    @Test
    void testGetScore3() {
        statistic = new Statistic(0, 16.82);
        int resultScore = statistic.getScore();
        assertEquals(0, resultScore);
    }

    @Test
    void testSetScore1() {
        statistic.setScore(920);
        assertEquals(920, statistic.getScore());
    }

    @Test
    void testSetScore2() {
        statistic.setScore(-230);
        assertEquals(-230, statistic.getScore());
    }

    @Test
    void testSetScore3() {
        statistic.setScore(0);
        assertEquals(0, statistic.getScore());
    }

    @Test
    void testGetValidTime() {
        statistic = new Statistic(290, 49.81);
        assertEquals(49.81, statistic.getTime());
    }

    @Test
    void testGetTimeBoundaryCase() {
        statistic = new Statistic(290, 0.00);
        assertEquals(0.00, statistic.getTime());
    }

    @Test
    void testGetInvalidTime() {
        statistic = new Statistic(290, -49.81);
        assertEquals(0, statistic.getTime());
    }

    @Test
    void testSetValidTime() {
        statistic.setTime(83.64);
        assertEquals(83.64, statistic.getTime());
    }

    @Test
    void testSetTimeBoundaryCase() {
        statistic.setTime(0);
        assertEquals(0, statistic.getTime());
    }

    @Test
    void testSetInvalidTime() {
        statistic.setTime(-64.38);
        assertEquals(0, statistic.getTime());
    }

}
