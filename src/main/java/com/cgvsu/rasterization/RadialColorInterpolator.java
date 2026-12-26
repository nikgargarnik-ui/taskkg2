package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public final class RadialColorInterpolator implements ColorInterpolator {
    private final Color startColor;
    private final Color endColor;

    public RadialColorInterpolator(final Color startColor, final Color endColor) {
        if (startColor == null || endColor == null) {
            throw new IllegalArgumentException("Colors must not be null");
        }
        this.startColor = startColor;
        this.endColor = endColor;
    }

    @Override
    public Color interpolate(final double t) {
        final double clamped = Math.max(0.0, Math.min(1.0, t));
        final double r = startColor.getRed() + (endColor.getRed() - startColor.getRed()) * clamped;
        final double g = startColor.getGreen() + (endColor.getGreen() - startColor.getGreen()) * clamped;
        final double b = startColor.getBlue() + (endColor.getBlue() - startColor.getBlue()) * clamped;
        final double a = startColor.getOpacity() + (endColor.getOpacity() - startColor.getOpacity()) * clamped;
        return new Color(r, g, b, a);
    }
}
