package com.mycompany.irr00_group_project.util;

import javafx.scene.paint.Color;
import java.security.SecureRandom;
import java.util.Random;

/** Class generating the colors.*/
public class ColorGenerator {
    private static final Random RNG = new SecureRandom();

    /**
     * Ala.
     * @param name The name used for conversion
     */
    public static Color forName(String name) {
        /// 1) Turn the name into a reproducible pseudo-random sequence
        long seed = name.toLowerCase().hashCode();        /// deterministic
        Random rng = new Random(seed);

        /// 2) Generate HSB values inside the pastel band
        double hue        = rng.nextDouble() * 360;       /// 0–360°
        double saturation = 0.30 + rng.nextDouble() * 0.15; /// 30–45 %
        double brightness = 0.85 + rng.nextDouble() * 0.07; /// 85–92 %

        /// 3) Convert to JavaFX colour
        return Color.hsb(hue, saturation, brightness);
    }

    /** Hex helper (e.g. “#A4C7ED”) */
    public static String hexForName(String name) {
        Color c = forName(name);
        return String.format("#%02X%02X%02X",
                (int) Math.round(c.getRed()   * 255),
                (int) Math.round(c.getGreen() * 255),
                (int) Math.round(c.getBlue()  * 255));
    }
}
