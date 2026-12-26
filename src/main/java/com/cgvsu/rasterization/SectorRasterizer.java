package com.cgvsu.rasterization;

import javafx.scene.image.PixelWriter;

public interface SectorRasterizer {
    void fillSector(PixelWriter pixelWriter, int width, int height, CircleSector sector);
}
