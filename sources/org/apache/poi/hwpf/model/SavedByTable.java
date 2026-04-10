package org.apache.poi.hwpf.model;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class SavedByTable {
    private SavedByEntry[] entries;

    public SavedByTable(byte[] bArr, int i10, int i11) {
        String[] sttbSavedBy = SttbUtils.readSttbSavedBy(bArr, i10);
        int length = sttbSavedBy.length / 2;
        this.entries = new SavedByEntry[length];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = i12 * 2;
            this.entries[i12] = new SavedByEntry(sttbSavedBy[i13], sttbSavedBy[i13 + 1]);
        }
    }

    public List<SavedByEntry> getEntries() {
        return Collections.unmodifiableList(Arrays.asList(this.entries));
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        SavedByEntry[] savedByEntryArr = this.entries;
        String[] strArr = new String[savedByEntryArr.length * 2];
        int i10 = 0;
        for (SavedByEntry savedByEntry : savedByEntryArr) {
            int i11 = i10 + 1;
            strArr[i10] = savedByEntry.getUserName();
            i10 += 2;
            strArr[i11] = savedByEntry.getSaveLocation();
        }
        SttbUtils.writeSttbSavedBy(strArr, hWPFOutputStream);
    }
}
