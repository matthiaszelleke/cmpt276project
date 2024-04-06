package com.sfu.group4.tile;

import java.awt.image.BufferedImage;

public class tile {
    
    public BufferedImage image;
    public boolean collision;

    // Constructor to set image and collision
    public tile(BufferedImage image, boolean collision) {
        this.image = image;
        this.collision = collision;
    }
}
