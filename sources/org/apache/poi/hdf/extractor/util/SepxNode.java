package org.apache.poi.hdf.extractor.util;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class SepxNode extends PropertyNode {
    int _index;

    public SepxNode(int i10, int i11, int i12, byte[] bArr) {
        super(i11, i12, bArr);
    }

    @Override // org.apache.poi.hdf.extractor.util.PropertyNode, java.lang.Comparable
    public int compareTo(Object obj) {
        return 0;
    }

    public byte[] getSepx() {
        return getGrpprl();
    }
}
