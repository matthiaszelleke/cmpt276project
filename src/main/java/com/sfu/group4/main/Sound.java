package com.sfu.group4.main;


import com.sfu.group4.resLoader.FileSoundLoader;
import com.sfu.group4.resLoader.SoundLoader;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.sound.sampled.*;


/**
 * Manages sound effects and music for the game. This includes loading sound files,
 * playing sounds, looping background music, and stopping playback.
 */
public class Sound {

    private final SoundLoader soundLoader;
    private Clip clip;// The audio clip that will be played
    private final List<URL> soundURLs = new ArrayList<>(); // List of URLs pointing to sound files


    /**
     * Constructs a Sound object and initializes it with sound files.
     * Sound files are loaded from the resources directory and converted into URLs.
     */
    public Sound(){
        // Initialize the soundLoader before using it to load sound files
        soundLoader = new FileSoundLoader();
        loadSounds();
    }

    private void loadSounds(){
        try {
            soundURLs.add(soundLoader.loadSound("/sound/title.wav"));
            soundURLs.add(soundLoader.loadSound("/sound/coin.wav"));
            soundURLs.add(soundLoader.loadSound("/sound/gameOver.wav"));
            soundURLs.add(soundLoader.loadSound("/sound/obstacle.wav"));
            soundURLs.add(soundLoader.loadSound("/sound/bonus.wav"));
            soundURLs.add(soundLoader.loadSound("/sound/win.wav"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Sets the current sound file to be played based on an index.
     *
     * @param i The index of the sound file in the {@code soundURL} array.
     */
    public void setFile(int i){
        if (i < 0 || i >= soundURLs.size()) {
            System.err.println("Sound index out of bounds");
            return;
        }
        try{
            AudioInputStream a = AudioSystem.getAudioInputStream(soundURLs.get(i));
            clip  = AudioSystem.getClip();
            clip.open(a);

        }catch(IOException | UnsupportedAudioFileException | LineUnavailableException e){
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
