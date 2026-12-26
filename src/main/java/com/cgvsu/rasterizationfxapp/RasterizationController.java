package com.cgvsu.rasterizationfxapp;

import com.cgvsu.rasterization.BarycentricTriangleRasterizer;
import com.cgvsu.rasterization.CircleSector;
import com.cgvsu.rasterization.ColorPoint;
import com.cgvsu.rasterization.Point2D;
import com.cgvsu.rasterization.ScanlineSectorRasterizer;
import com.cgvsu.rasterization.SectorRasterizer;
import com.cgvsu.rasterization.Triangle;
import com.cgvsu.rasterization.TriangleRasterizer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.PixelWriter;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

public class RasterizationController {

    @FXML
    AnchorPane anchorPane;
    @FXML
    private Canvas canvas;

    private final TriangleRasterizer triangleRasterizer = new BarycentricTriangleRasterizer();
    private final SectorRasterizer sectorRasterizer = new ScanlineSectorRasterizer();

    @FXML
    private void initialize() {
        anchorPane.prefWidthProperty().addListener((ov, oldValue, newValue) -> {
            canvas.setWidth(newValue.doubleValue());
            renderScene();
        });
        anchorPane.prefHeightProperty().addListener((ov, oldValue, newValue) -> {
            canvas.setHeight(newValue.doubleValue());
            renderScene();
        });

        renderScene();
    }

    private void renderScene() {
        final PixelWriter pixelWriter = canvas.getGraphicsContext2D().getPixelWriter();
        final int width = (int) canvas.getWidth();
        final int height = (int) canvas.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }

        sectorRasterizer.fillSector(
                pixelWriter,
                width,
                height,
                new CircleSector(new Point2D(400, 300), 180, -45, 55, Color.YELLOW, Color.CRIMSON)
        );

//        triangleRasterizer.fillTriangle(pixelWriter, width, height, new Triangle(
//                new ColorPoint(new Point2D(120, 460), Color.RED),
//                new ColorPoint(new Point2D(360, 120), Color.BLUE),
//                new ColorPoint(new Point2D(620, 440), Color.LIME)
//        ));
    }
}
