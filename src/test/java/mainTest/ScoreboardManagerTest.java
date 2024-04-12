package mainTest;
import com.sfu.group4.main.ScoreboardManager;
import com.sfu.group4.main.Statistic;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for ScoreboardManager
 * Uses Integration tests for csv file loading/reading
 * Tests: Loading and saving scores to and from CSV files.
 */

public class ScoreboardManagerTest {

    private String scoresFile;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private FileWriter fileWriter;
    private ArrayList<String> expectedCsvLines;
    private ArrayList<String> resultCsvLines;
    private ArrayList<Statistic> resultCsvStatistics;
    

    @BeforeEach
    void setup() {
        scoresFile = "src/main/resources/scores/scores.csv";

        try {
            bufferedReader = new BufferedReader(new FileReader(scoresFile));
            bufferedWriter = new BufferedWriter(new FileWriter(scoresFile, true));
            fileWriter = new FileWriter(scoresFile);

            fileWriter.write("");
            fileWriter.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        resultCsvLines = new ArrayList<>();
        expectedCsvLines = new ArrayList<>();

    }

    @Test
    void testSaveScores() {

        //the line that's expected to be in scores.csv
        expectedCsvLines.add("1000,25.0");

        Statistic newStatistic = new Statistic(1000, 25);

        //writing to the file using the method being tested
        ScoreboardManager.saveScore(newStatistic);

        String line;
        try {
            while ((line = bufferedReader.readLine()) != null) {
                //System.out.println(line);
                resultCsvLines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        
        String newlyAddedLineResult = resultCsvLines.get(0);
        String newlyAddedLineExpected = expectedCsvLines.get(0);

        assertTrue(newlyAddedLineResult.equals(newlyAddedLineExpected));

    }

    @Test
    void testLoadScores() {

        //the lines that are expected to be in the result_scores file
        expectedCsvLines.add("1000,25.0");
        expectedCsvLines.add("100,10.0");
        expectedCsvLines.add("500,15.0");
        expectedCsvLines.add("2000,60.0");
        expectedCsvLines.add("1500,45.0");

        try {
            bufferedWriter.flush();
            for (String expectedLine : expectedCsvLines) {
                    bufferedWriter.write(expectedLine);
                    bufferedWriter.newLine();
                    bufferedWriter.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bufferedWriter != null) {
                //try to close the stream
                try {
                    bufferedWriter.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        resultCsvStatistics = ScoreboardManager.loadScores();

        for (Statistic statistic : resultCsvStatistics) {
            String thisLine = statistic.getScore() + "," + statistic.getTime();
            resultCsvLines.add(thisLine);
        }

        assertTrue(resultCsvLines.equals(expectedCsvLines));
    }

}
