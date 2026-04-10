package org.apache.poi.hdf.model.hdftypes;

import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.hdf.model.hdftypes.definitions.TCAbstractType;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class TableCellDescriptor extends TCAbstractType implements HDFType {
    public static TableCellDescriptor convertBytesToTC(byte[] bArr, int i10) {
        TableCellDescriptor tableCellDescriptor = new TableCellDescriptor();
        short s9 = LittleEndian.getShort(bArr, i10);
        tableCellDescriptor.setFFirstMerged((s9 & 1) > 0);
        tableCellDescriptor.setFMerged((s9 & 2) > 0);
        tableCellDescriptor.setFVertical((s9 & 4) > 0);
        tableCellDescriptor.setFBackward((s9 & 8) > 0);
        tableCellDescriptor.setFRotateFont((s9 & 16) > 0);
        tableCellDescriptor.setFVertMerge((s9 & 32) > 0);
        tableCellDescriptor.setFVertRestart((s9 & 64) > 0);
        tableCellDescriptor.setVertAlign((byte) ((s9 & EscherProperties.FILL__FILLTYPE) >> 7));
        LittleEndian.getShort(bArr, i10 + 4);
        LittleEndian.getShort(bArr, i10 + 6);
        LittleEndian.getShort(bArr, i10 + 8);
        LittleEndian.getShort(bArr, i10 + 10);
        LittleEndian.getShort(bArr, i10 + 12);
        LittleEndian.getShort(bArr, i10 + 14);
        LittleEndian.getShort(bArr, i10 + 16);
        LittleEndian.getShort(bArr, i10 + 18);
        return tableCellDescriptor;
    }
}
