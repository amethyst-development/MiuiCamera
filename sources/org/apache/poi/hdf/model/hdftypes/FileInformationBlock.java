package org.apache.poi.hdf.model.hdftypes;

import org.apache.poi.hdf.model.hdftypes.definitions.FIBAbstractType;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class FileInformationBlock extends FIBAbstractType {
    public FileInformationBlock(byte[] bArr) {
        fillFields(bArr, (short) 0, 0);
    }
}
