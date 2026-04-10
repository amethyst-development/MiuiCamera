package org.apache.poi.sl.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface SimpleShape extends Shape {
    Fill getFill();

    Hyperlink getHyperlink();

    LineStyle getLineStyle();

    void setHyperlink(Hyperlink hyperlink);
}
