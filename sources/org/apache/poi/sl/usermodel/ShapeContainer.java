package org.apache.poi.sl.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface ShapeContainer {
    void addShape(Shape shape);

    Shape[] getShapes();

    boolean removeShape(Shape shape);
}
