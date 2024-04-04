package com.sfu.group4.Entity;

import java.awt.image.BufferedImage;
import java.io.IOException;

public interface ImageLoader {
    BufferedImage loadImage(String path) throws IOException;
}
