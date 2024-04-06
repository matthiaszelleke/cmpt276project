package com.sfu.group4.Screens;

import java.awt.Font;

public class FontFactory {

    private static String fontType = "Arial";

    public static Font createFont(int size) {
        return new Font(fontType,Font.PLAIN, size);
    }
}
