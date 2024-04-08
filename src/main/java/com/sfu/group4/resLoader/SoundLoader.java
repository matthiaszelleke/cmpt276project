package com.sfu.group4.resLoader;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

public interface SoundLoader {
    URL loadSound(String path) throws IOException, URISyntaxException;
}