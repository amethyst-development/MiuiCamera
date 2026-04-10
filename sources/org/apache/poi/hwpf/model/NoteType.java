package org.apache.poi.hwpf.model;

import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public enum NoteType {
    ENDNOTE(46, 47),
    FOOTNOTE(2, 3);

    private final int fibDescriptorsFieldIndex;
    private final int fibTextPositionsFieldIndex;

    NoteType(int i10, int i11) {
        this.fibDescriptorsFieldIndex = i10;
        this.fibTextPositionsFieldIndex = i11;
    }

    public int getFibDescriptorsFieldIndex() {
        return this.fibDescriptorsFieldIndex;
    }

    public int getFibTextPositionsFieldIndex() {
        return this.fibTextPositionsFieldIndex;
    }
}
