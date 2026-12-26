package com.cgvsu.rasterization;

import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public final class ScanlineSectorRasterizer implements SectorRasterizer {

    @Override
    public void fillSector(
            final PixelWriter pixelWriter,
            final int width,
            final int height,
            final CircleSector sector
    ) {
        if (pixelWriter == null || sector == null || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Invalid sector rasterization arguments");
        }

        final Point2D center = sector.getCenter();
        final int cx = center.getX();
        final int cy = center.getY();
        final int r = sector.getRadius();

        final int minY = Math.max(0, cy - r);
        final int maxY = Math.min(height - 1, cy + r);
        final int minXBound = Math.max(0, cx - r);
        final int maxXBound = Math.min(width - 1, cx + r);

        final ColorInterpolator interpolator = new RadialColorInterpolator(
                sector.getInnerColor(),
                sector.getOuterColor()
        );

        for (int y = minY; y <= maxY; y++) {
            final double dy = y - cy;
            final double spanSq = (double) r * r - dy * dy;
            if (spanSq < 0.0) {
                continue;
            }
            final int spanX = (int) Math.floor(Math.sqrt(spanSq));
            final int rowStartX = Math.max(minXBound, cx - spanX);
            final int rowEndX = Math.min(maxXBound, cx + spanX);

            for (int x = rowStartX; x <= rowEndX; x++) {
                if (!sector.contains(x, y)) {
                    continue;
                }
                final double dx = x - cx;
                final double t = Math.sqrt(dx * dx + dy * dy) / r;
                final Color color = interpolator.interpolate(t);
                pixelWriter.setColor(x, y, color);
            }
        }
    }
}
