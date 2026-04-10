package org.apache.poi.hslf;

import java.io.FileNotFoundException;
import org.apache.poi.hslf.exceptions.CorruptPowerPointFileException;
import org.apache.poi.hslf.record.CurrentUserAtom;
import org.apache.poi.hslf.record.DocumentEncryptionAtom;
import org.apache.poi.hslf.record.PersistPtrHolder;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.UserEditAtom;

/* JADX INFO: loaded from: classes7.dex */
public final class EncryptedSlideShow {
    public static boolean checkIfEncrypted(HSLFSlideShow hSLFSlideShow) {
        try {
            hSLFSlideShow.getPOIFSDirectory().getEntry("EncryptedSummary");
            return true;
        } catch (FileNotFoundException unused) {
            return fetchDocumentEncryptionAtom(hSLFSlideShow) != null;
        }
    }

    public static DocumentEncryptionAtom fetchDocumentEncryptionAtom(HSLFSlideShow hSLFSlideShow) {
        CurrentUserAtom currentUserAtom = hSLFSlideShow.getCurrentUserAtom();
        if (currentUserAtom.getCurrentEditOffset() != 0) {
            if (currentUserAtom.getCurrentEditOffset() > hSLFSlideShow.getUnderlyingBytes().length) {
                throw new CorruptPowerPointFileException("The CurrentUserAtom claims that the offset of last edit details are past the end of the file");
            }
            try {
                Record recordBuildRecordAtOffset = Record.buildRecordAtOffset(hSLFSlideShow.getUnderlyingBytes(), (int) currentUserAtom.getCurrentEditOffset());
                if (recordBuildRecordAtOffset == null || !(recordBuildRecordAtOffset instanceof UserEditAtom)) {
                    return null;
                }
                Record recordBuildRecordAtOffset2 = Record.buildRecordAtOffset(hSLFSlideShow.getUnderlyingBytes(), ((UserEditAtom) recordBuildRecordAtOffset).getPersistPointersOffset());
                if (!(recordBuildRecordAtOffset2 instanceof PersistPtrHolder)) {
                    return null;
                }
                PersistPtrHolder persistPtrHolder = (PersistPtrHolder) recordBuildRecordAtOffset2;
                int i10 = -1;
                for (int i11 : persistPtrHolder.getKnownSlideIDs()) {
                    if (i11 > i10) {
                        i10 = i11;
                    }
                }
                if (i10 == -1) {
                    return null;
                }
                Record recordBuildRecordAtOffset3 = Record.buildRecordAtOffset(hSLFSlideShow.getUnderlyingBytes(), persistPtrHolder.getSlideLocationsLookup().get(Integer.valueOf(i10)).intValue());
                if (recordBuildRecordAtOffset3 instanceof DocumentEncryptionAtom) {
                    return (DocumentEncryptionAtom) recordBuildRecordAtOffset3;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                return null;
            }
        }
        return null;
    }
}
