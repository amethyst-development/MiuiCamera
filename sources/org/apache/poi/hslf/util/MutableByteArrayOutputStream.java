package org.apache.poi.hslf.util;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class MutableByteArrayOutputStream extends ByteArrayOutputStream {
    public int getBytesWritten() {
        return -1;
    }

    public void overwrite(byte[] bArr, int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public void write(int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
    }
}
