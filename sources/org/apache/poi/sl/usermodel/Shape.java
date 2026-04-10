package org.apache.poi.sl.usermodel;

import java.awt.geom.Rectangle2D;

/* JADX INFO: loaded from: classes7.dex */
public interface Shape {
    Rectangle2D getAnchor();

    Shape getParent();

    int getShapeType();

    void moveTo(float f10, float f11);

    void setAnchor(Rectangle2D rectangle2D);
}
