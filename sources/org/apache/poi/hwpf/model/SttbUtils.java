package org.apache.poi.hwpf.model;

import java.io.IOException;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class SttbUtils {
    private static final int CDATA_SIZE_STTBF_BKMK = 2;
    private static final int CDATA_SIZE_STTBF_R_MARK = 2;
    private static final int CDATA_SIZE_STTB_SAVED_BY = 2;

    public static String[] readSttbSavedBy(byte[] bArr, int i10) {
        return new Sttb(2, bArr, i10).getData();
    }

    public static String[] readSttbfBkmk(byte[] bArr, int i10) {
        return new Sttb(2, bArr, i10).getData();
    }

    public static String[] readSttbfRMark(byte[] bArr, int i10) {
        return new Sttb(2, bArr, i10).getData();
    }

    public static void writeSttbSavedBy(String[] strArr, HWPFOutputStream hWPFOutputStream) throws IOException {
        hWPFOutputStream.write(new Sttb(2, strArr).serialize());
    }

    public static void writeSttbfBkmk(String[] strArr, HWPFOutputStream hWPFOutputStream) throws IOException {
        hWPFOutputStream.write(new Sttb(2, strArr).serialize());
    }

    public static void writeSttbfRMark(String[] strArr, HWPFOutputStream hWPFOutputStream) throws IOException {
        hWPFOutputStream.write(new Sttb(2, strArr).serialize());
    }
}
