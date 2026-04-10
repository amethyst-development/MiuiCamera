package org.apache.poi.ss.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface Picture {
    PictureData getPictureData();

    ClientAnchor getPreferredSize();

    void resize();

    void resize(double d);
}
