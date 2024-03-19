package com.sfu.group4.main;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import javax.sound.sampled.Clip;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.AudioInputStream;

/**
 * Manages sound effects and music for the game. This includes loading sound files,
 * playing sounds, looping background music, and stopping playback.
 */
public class Sound {
    Clip clip;// The audio clip that will be played
    URL soundURL[] = new URL[10];// Array of URLs pointing to sound files

    /**
     * Constructs a Sound object and initializes it with sound files.
     * Sound files are loaded from the resources directory and converted into URLs.
     */
    public Sound(){
        try {
            soundURL[0] = new File("src/main/java/resources/sound/title.wav").toURI().toURL();
            soundURL[1] = new File("src/main/java/resources/sound/coin.wav").toURI().toURL();
            soundURL[2] = new File("src/main/java/resources/sound/gameOver.wav").toURI().toURL();
            soundURL[3] = new File("src/main/java/resources/sound/obstacle.wav").toURI().toURL();
            soundURL[4] = new File("src/main/java/resources/sound/bonus.wav").toURI().toURL();
            soundURL[5] = new File("src/main/java/resources/sound/win.wav").toURI().toURL();
            
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Sets the current sound file to be played based on an index.
     *
     * @param i The index of the sound file in the {@code soundURL} array.
     */
    public void setFile(int i){
        try{
            AudioInputStream a = AudioSystem.getAudioInputStream(soundURL[i]);
            clip  = AudioSystem.getClip();
            clip.open(a);

        }catch(Exception e){
            e.printStackTrace();
        }
    
    }

    /**
     * Starts playback of the sound clip.
     */
    public void play(){
        clip.start();
    }

    /**
     * Loops the current sound clip continuously.
     */
    public void loop(){
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    /**
     * Stops playback of the sound clip.
     */
    public void stop(){
        clip.stop();
    }

}
