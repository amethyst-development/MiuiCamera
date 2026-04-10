package org.apache.poi.hssf.usermodel;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface HSSFShapeContainer extends Iterable<HSSFShape> {
    void addShape(HSSFShape hSSFShape);

    void clear();

    List<HSSFShape> getChildren();

    int getX1();

    int getX2();

    int getY1();

    int getY2();

    boolean removeShape(HSSFShape hSSFShape);

    void setCoordinates(int i10, int i11, int i12, int i13);
}
