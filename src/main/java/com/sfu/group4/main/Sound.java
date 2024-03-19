package com.sfu.group4.main;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import javax.sound.sampled.Clip;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.AudioInputStream;

public class Sound {
    Clip clip;
    URL soundURL[] = new URL[10];

    public Sound(){
        try {
            soundURL[0] = new File("src/main/java/res/sound/title.wav").toURI().toURL();
            soundURL[1] = new File("src/main/java/res/sound/coin.wav").toURI().toURL();
            soundURL[2] = new File("src/main/java/res/sound/gameOver.wav").toURI().toURL();
            soundURL[3] = new File("src/main/java/res/sound/obstacle.wav").toURI().toURL();
            soundURL[4] = new File("src/main/java/res/sound/bonus.wav").toURI().toURL();
            soundURL[5] = new File("src/main/java/res/sound/win.wav").toURI().toURL();
            
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    public void setFile(int i){
        try{
            AudioInputStream a = AudioSystem.getAudioInputStream(soundURL[i]);
            clip  = AudioSystem.getClip();
            clip.open(a);

        }catch(Exception e){
            e.printStackTrace();
        }
    
    }

    public void play(){
        clip.start();
    }

    public void loop(){
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stop(){
        clip.stop();
    }

}
