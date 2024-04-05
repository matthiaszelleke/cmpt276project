package com.sfu.group4.resLoader;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Objects;

public class FileSoundLoader implements SoundLoader {

    @Override
    public URL loadSound(String path) throws IOException, URISyntaxException {
        return Objects.requireNonNull(getClass().getResource(path)).toURI().toURL();
    }
}
