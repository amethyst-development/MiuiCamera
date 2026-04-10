package org.apache.poi.hwpf.model;

import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public enum FSPADocumentPart {
    HEADER(41),
    MAIN(40);

    private final int fibFieldsField;

    FSPADocumentPart(int i10) {
        this.fibFieldsField = i10;
    }

    public int getFibFieldsField() {
        return this.fibFieldsField;
    }
}
