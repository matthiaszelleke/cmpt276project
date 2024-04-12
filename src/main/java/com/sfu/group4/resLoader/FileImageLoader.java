package com.sfu.group4.resLoader;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;
/**
 * Class that handles all image loading
 * Prevents copy pasting the same code over and over again
 */

public class FileImageLoader implements ImageLoader {
    @Override
    public BufferedImage loadImage(String path) throws IOException {
        return ImageIO.read(Objects.requireNonNull(getClass().getResource(path)));
    }
}
