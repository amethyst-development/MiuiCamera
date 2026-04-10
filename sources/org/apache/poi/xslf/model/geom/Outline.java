package org.apache.poi.xslf.model.geom;

import java.awt.Shape;

/* JADX INFO: loaded from: classes7.dex */
public class Outline {
    private Path path;
    private Shape shape;

    public Outline(Shape shape, Path path) {
        this.shape = shape;
        this.path = path;
    }

    public Shape getOutline() {
        return this.shape;
    }

    public Path getPath() {
        return this.path;
    }
}
