package org.apache.poi.hdf.model.hdftypes;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class SepxNode extends PropertyNode {
    int _index;

    public SepxNode(int i10, int i11, int i12, byte[] bArr) {
        super(i11, i12, bArr);
    }

    @Override // org.apache.poi.hdf.model.hdftypes.PropertyNode, java.lang.Comparable
    public int compareTo(Object obj) {
        return 0;
    }

    public byte[] getSepx() {
        return getGrpprl();
    }
}
