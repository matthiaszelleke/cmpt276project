package com.sfu.group4.resLoader;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Objects;
/**
 * Class that handles all sound loading
 * Prevents copy pasting the same code over and over again
 */

public class FileSoundLoader implements SoundLoader {

    @Override
    public URL loadSound(String path) throws IOException, URISyntaxException {
        return Objects.requireNonNull(getClass().getResource(path)).toURI().toURL();
    }
}
