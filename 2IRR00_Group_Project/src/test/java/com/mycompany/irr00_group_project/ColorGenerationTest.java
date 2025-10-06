package com.mycompany.irr00_group_project.util;

import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ColorGeneratorTest {

    @Test
    void testForNameIsDeterministic() {
        Color first  = ColorGenerator.forName("Florin");
        Color second = ColorGenerator.forName("Florin");
        assertEquals(first, second, "forName must return the same color for the same input");
    }

    @Test
    void testForDifferentNamesProduceDifferentColors() {
        Color a = ColorGenerator.forName("Andrei");
        Color b = ColorGenerator.forName("Bogdan");
        assertNotEquals(a, b, "Different names should produce different colors (very unlikely to collide)");
    }

    @Test
    void testHSBRangesArePastel() {
        Color c = ColorGenerator.forName("Chucky");
        /// Hue in [0, 360)
        assertTrue(c.getHue()   >= 0.0 && c.getHue()   < 360.0,
                "Hue should be between 0° and 360°");

        /// Saturation in [0.30, 0.30+0.15)= [0.30,0.45)
        assertTrue(c.getSaturation() >= 0.30 && c.getSaturation() < 0.45,
                "Saturation should be between 0.30 and 0.45 for pastel");

        /// Brightness in [0.85, 0.85+0.07)= [0.85,0.92)
        assertTrue(c.getBrightness() >= 0.85 && c.getBrightness() < 0.92,
                "Brightness should be between 0.85 and 0.92 for pastel");
    }

    @Test
    void testHexFormat() {
        String hex = ColorGenerator.hexForName("HexTest");
        /// Must be # followed by 6 hex digits
        assertTrue(hex.matches("^#[0-9A-F]{6}$"),
                "hexForName should return a string like “#A4C7ED”");
    }

    @Test
    void testHexMatchesColor() {
        String name = "Consistency";
        Color c = ColorGenerator.forName(name);
        String hex = ColorGenerator.hexForName(name);

        // Convert Color to hex manually
        int r = (int) Math.round(c.getRed()   * 255);
        int g = (int) Math.round(c.getGreen() * 255);
        int b = (int) Math.round(c.getBlue()  * 255);
        String expected = String.format("#%02X%02X%02X", r, g, b);

        assertEquals(expected, hex,
                "hexForName must match the RGB values from forName()");
    }
}
