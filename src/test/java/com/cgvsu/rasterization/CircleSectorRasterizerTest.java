package com.cgvsu.rasterization;

import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CircleSectorRasterizerTest {

    @Test
    void centerIsInsideSector() {
        CircleSector sector = new CircleSector(
                new Point2D(100, 100), 50, 0, 90, Color.WHITE, Color.BLUE
        );
        assertTrue(sector.contains(100, 100));
    }

    @Test
    void outsideRadiusIsRejected() {
        CircleSector sector = new CircleSector(
                new Point2D(100, 100), 50, 0, 90, Color.WHITE, Color.BLUE
        );
        assertFalse(sector.contains(160, 100));
    }

    @Test
    void radialInterpolationEndpoints() {
        RadialColorInterpolator interp = new RadialColorInterpolator(Color.BLACK, Color.WHITE);
        assertEquals(0.0, interp.interpolate(0.0).getRed(), 1e-9);
        assertEquals(1.0, interp.interpolate(1.0).getRed(), 1e-9);
    }

    @Test
    void invalidRadiusThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new CircleSector(new Point2D(0, 0), 0, 0, 90, Color.RED, Color.BLUE)
        );
    }
}
