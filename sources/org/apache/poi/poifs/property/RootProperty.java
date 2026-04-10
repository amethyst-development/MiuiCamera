package org.apache.poi.poifs.property;

import org.apache.poi.poifs.storage.SmallDocumentBlock;

/* JADX INFO: loaded from: classes7.dex */
public final class RootProperty extends DirectoryProperty {
    private static final String NAME = "Root Entry";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RootProperty() {
        super(NAME);
        setNodeColor((byte) 1);
        setPropertyType((byte) 5);
        setStartBlock(-2);
    }

    @Override // org.apache.poi.poifs.property.Property
    public String getName() {
        return NAME;
    }

    @Override // org.apache.poi.poifs.property.Property
    public void setSize(int i10) {
        super.setSize(SmallDocumentBlock.calcSize(i10));
    }

    public RootProperty(int i10, byte[] bArr, int i11) {
        super(i10, bArr, i11);
    }
}
