package com.sfu.group4.main;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.util.ArrayList;

public class ScoreboardManager {

    private static int times = 0;

    private static final String scoresFile = "src/main/java/res/scores/scores.csv";

    public static void saveScores(ArrayList<Statistic> statistics) {
        BufferedWriter bufferedWriter = null;

        try {
            bufferedWriter = new BufferedWriter(new FileWriter(scoresFile, true));

            if (times < 1) {
                //save score in this format in csv, dont overwrite the file
                Statistic mostRecentStatistic = statistics.get(statistics.size()-1);
                bufferedWriter.write(mostRecentStatistic.getScore() + "," + mostRecentStatistic.getTime() + "\n");
                times++;
            }
        } catch (IOException e) { //if there's an issue writing to the file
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
    }


    public static ArrayList<Statistic> loadScores() {
        BufferedReader bufferedReader = null;
        ArrayList<Statistic> statistics = new ArrayList<>();

        try {
            File scoresFileObject = new File(scoresFile);
            if (scoresFileObject.length() > 0) { 
                //the file of scores is non-empty
                bufferedReader = new BufferedReader(new FileReader(scoresFile));

                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    String[] statisticData = line.split(",");

                    int newScore = Integer.parseInt(statisticData[0]);
                    double newTime = Double.parseDouble(statisticData[1]);

                    statistics.add(new Statistic(newScore, newTime));
                }
            } else {
                throw new EmptyFileException("Unable to read from an empty file");
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (EmptyFileException e) {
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

        return statistics;
    }
}
