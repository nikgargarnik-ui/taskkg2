package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public final class CircleSector {
    private final Point2D center;
    private final int radius;
    private final double startAngleDeg;
    private final double endAngleDeg;
    private final Color innerColor;
    private final Color outerColor;

    public CircleSector(
            final Point2D center,
            final int radius,
            final double startAngleDeg,
            final double endAngleDeg,
            final Color innerColor,
            final Color outerColor
    ) {
        if (center == null || innerColor == null || outerColor == null) {
            throw new IllegalArgumentException("Center and colors must not be null");
        }
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.center = center;
        this.radius = radius;
        this.startAngleDeg = normalizeAngle(startAngleDeg);
        this.endAngleDeg = normalizeAngle(endAngleDeg);
        this.innerColor = innerColor;
        this.outerColor = outerColor;
    }

    public Point2D getCenter() {
        return center;
    }

    public int getRadius() {
        return radius;
    }

    public double getStartAngleDeg() {
        return startAngleDeg;
    }

    public double getEndAngleDeg() {
        return endAngleDeg;
    }

    public Color getInnerColor() {
        return innerColor;
    }

    public Color getOuterColor() {
        return outerColor;
    }

    public double getSweepAngleDeg() {
        double sweep = endAngleDeg - startAngleDeg;
        if (sweep < 0) {
            sweep += 360.0;
        }
        return sweep == 0.0 ? 360.0 : sweep;
    }

    public boolean contains(final int x, final int y) {
        final double dx = x - center.getX();
        final double dy = y - center.getY();
        final double distSq = dx * dx + dy * dy;
        if (distSq > (double) radius * radius) {
            return false;
        }
        if (distSq == 0.0) {
            return true;
        }

        final double sweep = getSweepAngleDeg();
        if (sweep >= 360.0) {
            return true;
        }

        // Проверка через векторное произведение (аналог M_z и N_z из методички)
        // с корректной обработкой секторов больше 180 градусов.
        final double startRad = Math.toRadians(startAngleDeg);
        final double endRad = Math.toRadians(startAngleDeg + sweep);

        final double ax = Math.cos(startRad);
        final double ay = Math.sin(startRad);
        final double bx = Math.cos(endRad);
        final double by = Math.sin(endRad);

        final double crossAB = ax * by - ay * bx;
        final double crossAP = ax * dy - ay * dx;
        final double crossPB = dx * by - dy * bx;

        if (crossAB >= 0.0) {
            return crossAP >= -1e-9 && crossPB >= -1e-9;
        } else {
            return !(crossAP < -1e-9 && crossPB < -1e-9);
        }
    }

    private static double normalizeAngle(final double angleDeg) {
        double res = angleDeg % 360.0;
        if (res < 0) {
            res += 360.0;
        }
        return res;
    }
}
