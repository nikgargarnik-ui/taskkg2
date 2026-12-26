package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

@FunctionalInterface
public interface ColorInterpolator {
    Color interpolate(double t);
}
