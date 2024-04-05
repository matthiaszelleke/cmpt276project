package com.sfu.group4.main;

import com.sfu.group4.main.ImageLoader;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class FileImageLoader implements ImageLoader {
    public BufferedImage loadImage(String path) throws IOException {
        return ImageIO.read(Objects.requireNonNull(getClass().getResource(path)));
    }
}
