package com.sfu.group4.main;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.util.ArrayList;

public class ScoreboardManager {

    private static final String scoresFile = "src/main/java/res/scores/scores.txt";

    public static void saveScores(ArrayList<String> scores) {
        BufferedWriter bufferedWriter = null;

        try {
            bufferedWriter = new BufferedWriter(new FileWriter(scoresFile));

            bufferedWriter.write("hello world\n");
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


    public static ArrayList<String> loadScores() {
        ArrayList<String> scores = new ArrayList<>(0);
        BufferedReader bufferedReader = null;

        try {
            File scoresFileObject = new File(scoresFile);
            if (scoresFileObject.length() > 0) { 
                //the file of scores is non-empty
                bufferedReader = new BufferedReader(new FileReader(scoresFile));

                String line;
                while (bufferedReader.readLine() != null) {
                    String score = bufferedReader.readLine();
                    if (scores.size() > 0) {
                        scores.set(0, score);
                    } else {
                        scores.add(score);
                    }
                }
            } else {
                System.out.println("No scores in the scores file");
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

        return scores;
    }
}
