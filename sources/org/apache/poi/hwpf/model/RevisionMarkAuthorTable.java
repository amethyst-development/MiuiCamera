package org.apache.poi.hwpf.model;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class RevisionMarkAuthorTable {
    private String[] entries;

    public RevisionMarkAuthorTable(byte[] bArr, int i10, int i11) throws IOException {
        this.entries = SttbUtils.readSttbfRMark(bArr, i10);
    }

    public String getAuthor(int i10) {
        if (i10 >= 0) {
            String[] strArr = this.entries;
            if (i10 < strArr.length) {
                return strArr[i10];
            }
        }
        return null;
    }

    public List<String> getEntries() {
        return Collections.unmodifiableList(Arrays.asList(this.entries));
    }

    public int getSize() {
        return this.entries.length;
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        SttbUtils.writeSttbfRMark(this.entries, hWPFOutputStream);
    }
}
