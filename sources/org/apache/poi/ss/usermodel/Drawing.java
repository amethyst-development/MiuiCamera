package org.apache.poi.ss.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface Drawing {
    ClientAnchor createAnchor(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17);

    Comment createCellComment(ClientAnchor clientAnchor);

    Chart createChart(ClientAnchor clientAnchor);

    Picture createPicture(ClientAnchor clientAnchor, int i10);
}
